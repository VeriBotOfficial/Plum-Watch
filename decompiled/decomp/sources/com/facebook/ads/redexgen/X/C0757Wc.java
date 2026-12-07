package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0757Wc implements InterfaceC0258Ba, InterfaceC0264Bj {
    public static byte[] A0J;
    public static String[] A0K = {"NMENm2VVY4CjFU7qkzTmTxviYk7AnS7Z", "JBVFfjWytxpjUnZZ6lInsU7tzfFzOPaX", "YaevPinMBRqhVFzNm59vwI8bFO4cI8AD", "52TqclTutshaaFkrwJ4nyJTeA2xWvRpu", "JGseDZtum4mqdbq3nSxMUnsGXrSMUYmk", "xuKwDkc3QqvJvTm3i1k9vAbPWWVSjov2", "2GdyUNwnHd6eSNq3THJOdF5Wjs3u7UdX", "VVA8bJ0ju0kVaqoWpNH4VPWsYewebzZE"};
    public static final InterfaceC0261Bd A0L;
    public static final int A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public InterfaceC0260Bc A09;
    public C0394Hh A0A;
    public boolean A0B;
    public CG[] A0C;
    public long[][] A0D;
    public final int A0E;
    public final C0394Hh A0F;
    public final C0394Hh A0G;
    public final C0394Hh A0H;
    public final ArrayDeque<C0764Wk> A0I;

    public static String A04(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0J = new byte[]{107, 94, 69, 71, 10, 89, 67, 80, 79, 10, 70, 79, 89, 89, 10, 94, 66, 75, 68, 10, 66, 79, 75, 78, 79, 88, 10, 70, 79, 68, 77, 94, 66, 10, 2, 95, 68, 89, 95, 90, 90, 69, 88, 94, 79, 78, 3, 4, 104, 109, 57, 57};
    }

    static {
        A07();
        A0L = new C0758Wd();
        A0M = C0409Hx.A08(A04(48, 4, 57));
    }

    public C0757Wc() {
        this(0);
    }

    public C0757Wc(int r3) {
        this.A0E = r3;
        this.A0F = new C0394Hh(16);
        this.A0I = new ArrayDeque<>();
        this.A0H = new C0394Hh(C0390Hd.A03);
        this.A0G = new C0394Hh(4);
        this.A06 = -1;
    }

    private int A00(long j) {
        long sampleAccumulatedBytes = Long.MAX_VALUE;
        int r6 = 1;
        int r16 = -1;
        long j2 = Long.MAX_VALUE;
        long j3 = Long.MAX_VALUE;
        int trackIndex = 1;
        int minAccumulatedBytesTrackIndex = -1;
        int r5 = 0;
        while (true) {
            CG[] cgArr = this.A0C;
            if (r5 >= cgArr.length) {
                if (j3 == Long.MAX_VALUE || trackIndex == 0) {
                    return r16;
                }
                long preferredSkipAmount = 10485760 + j3;
                if (j2 < preferredSkipAmount) {
                    return r16;
                }
                return minAccumulatedBytesTrackIndex;
            }
            CG cg = cgArr[r5];
            int r3 = cg.A00;
            if (r3 != cg.A03.A01) {
                long j4 = cg.A03.A06[r3];
                String[] strArr = A0K;
                if (strArr[2].charAt(0) == strArr[4].charAt(0)) {
                    throw new RuntimeException();
                }
                A0K[7] = "SNUxNBsUQVazn7VwiZNUPsjETt3vlrb9";
                long j5 = this.A0D[r5][r3];
                long j6 = j4 - j;
                int r1 = (j6 < 0 || j6 >= 262144) ? 1 : 0;
                if ((r1 == 0 && r6 != 0) || (r1 == r6 && j6 < sampleAccumulatedBytes)) {
                    r6 = r1;
                    sampleAccumulatedBytes = j6;
                    r16 = r5;
                    j2 = j5;
                }
                if (j5 < j3) {
                    j3 = j5;
                    trackIndex = r1;
                    minAccumulatedBytesTrackIndex = r5;
                }
            }
            r5++;
        }
    }

    private int A01(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        int r0;
        long jA7a = interfaceC0259Bb.A7a();
        if (this.A06 == -1) {
            int r1 = A00(jA7a);
            this.A06 = r1;
            if (r1 == -1) {
                return -1;
            }
        }
        CG cg = this.A0C[this.A06];
        InterfaceC0267Bm trackOutput = cg.A01;
        int r9 = cg.A00;
        long j = cg.A03.A06[r9];
        int r8 = cg.A03.A05[r9];
        long j2 = (j - jA7a) + ((long) this.A04);
        if (j2 < 0 || j2 >= 262144) {
            c0263Bh.A00 = j;
            return 1;
        }
        if (cg.A02.A02 == 1) {
            j2 += 8;
            r8 -= 8;
        }
        interfaceC0259Bb.AFe((int) j2);
        int sampleSize = cg.A02.A01;
        String[] strArr = A0K;
        if (strArr[5].charAt(6) == strArr[3].charAt(6)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0K;
        strArr2[2] = "Kr0RNkXRcq3MKFcdyeDViEL730qvS1Or";
        strArr2[4] = "dsHpYadjIesMKkl8nKWo5Xy2zI1EHMvq";
        if (sampleSize != 0) {
            byte[] bArr = this.A0G.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int nalUnitLengthFieldLength = cg.A02.A01;
            int r4 = 4 - cg.A02.A01;
            while (this.A04 < r8) {
                int r2 = this.A05;
                if (r2 == 0) {
                    interfaceC0259Bb.readFully(this.A0G.A00, r4, nalUnitLengthFieldLength);
                    this.A0G.A0Y(0);
                    this.A05 = this.A0G.A0H();
                    this.A0H.A0Y(0);
                    trackOutput.AEr(this.A0H, 4);
                    this.A04 += 4;
                    r8 += r4;
                } else {
                    int r3 = trackOutput.AEq(interfaceC0259Bb, r2, false);
                    this.A04 += r3;
                    this.A05 -= r3;
                }
            }
            r0 = 0;
        } else {
            while (true) {
                int r5 = this.A04;
                if (r5 >= r8) {
                    break;
                }
                int r6 = trackOutput.AEq(interfaceC0259Bb, r8 - r5, false);
                this.A04 += r6;
                this.A05 -= r6;
            }
            r0 = 0;
        }
        long[] jArr = cg.A03.A07;
        String[] strArr3 = A0K;
        if (strArr3[0].charAt(11) != strArr3[1].charAt(11)) {
            A0K[6] = "rOKgrdqhHdXOkXubOIefZGVtdh7cvyNY";
            trackOutput.AEs(jArr[r9], cg.A03.A04[r9], r8, 0, null);
            cg.A00 += 0;
            this.A06 = -1;
            this.A04 = r0;
            this.A05 = r0;
            return r0;
        }
        A0K[6] = "wHchi0wLq1ErSeSpKTFcZRDvkUCQV0RS";
        trackOutput.AEs(jArr[r9], cg.A03.A04[r9], r8, 0, null);
        cg.A00++;
        this.A06 = -1;
        this.A04 = r0;
        this.A05 = r0;
        return r0;
    }

    public static int A02(CP cp, long j) {
        int r1 = cp.A00(j);
        if (r1 == -1) {
            return cp.A01(j);
        }
        return r1;
    }

    public static long A03(CP cp, long j, long j2) {
        int r1 = A02(cp, j);
        if (r1 == -1) {
            return j2;
        }
        long jMin = Math.min(cp.A06[r1], j2);
        if (A0K[6].charAt(20) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A0K;
        strArr[5] = "p3vbyKglgBhvg6ga7RihuDYjPakbSwaT";
        strArr[3] = "aiiDKqFmbgCXZZv8uVJN0mXFbRvDRlE6";
        return jMin;
    }

    private ArrayList<CP> A05(C0764Wk c0764Wk, C0262Be c0262Be, boolean z) throws C02129d {
        CM cmA0C;
        ArrayList<CP> arrayList = new ArrayList<>();
        for (int r2 = 0; r2 < c0764Wk.A01.size(); r2++) {
            C0764Wk c0764Wk2 = c0764Wk.A01.get(r2);
            int i = ((C1) c0764Wk2).A00;
            if (i == C1.A1M && (cmA0C = C6.A0C(c0764Wk2, c0764Wk.A07(C1.A0o), -9223372036854775807L, null, z, this.A0B)) != null) {
                CP cpA0E = C6.A0E(cmA0C, c0764Wk2.A06(C1.A0e).A06(C1.A0i).A06(C1.A17), c0262Be);
                if (cpA0E.A01 != 0) {
                    arrayList.add(cpA0E);
                }
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A03 = 0;
        this.A00 = 0;
    }

    private void A08(long j) throws C02129d {
        while (true) {
            boolean zIsEmpty = this.A0I.isEmpty();
            if (A0K[7].charAt(14) == 'r') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[0] = "xKK31fned0mjTVppOAxzoNj9viNrlryO";
            strArr[1] = "3HkC7zoZl6jjTlZPcBHC3lXiUTtQlSXh";
            if (!zIsEmpty && this.A0I.peek().A00 == j) {
                C0764Wk c0764WkPop = this.A0I.pop();
                if (((C1) c0764WkPop).A00 == C1.A0k) {
                    A0A(c0764WkPop);
                    this.A0I.clear();
                    this.A03 = 2;
                } else if (!this.A0I.isEmpty()) {
                    C0764Wk containerAtom = this.A0I.peek();
                    containerAtom.A08(c0764WkPop);
                }
            } else {
                if (this.A03 != 2) {
                    A06();
                    return;
                }
                return;
            }
        }
    }

    private void A09(long j) {
        for (CG cg : this.A0C) {
            CP cp = cg.A03;
            int r1 = cp.A00(j);
            if (r1 == -1) {
                r1 = cp.A01(j);
            }
            cg.A00 = r1;
            if (A0K[6].charAt(20) == 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[5] = "MNnvCsSYuz9FkO9KQczdYnABN7zTLwyu";
            strArr[3] = "oflUn1lXrJVPIzwz3GYNJmaWxDOTuoWv";
        }
    }

    private void A0A(C0764Wk c0764Wk) throws C02129d {
        ArrayList<CP> arrayListA05;
        int trackCount = -1;
        long jMax = -9223372036854775807L;
        ArrayList arrayList = new ArrayList();
        Metadata metadataA0F = null;
        C0262Be c0262Be = new C0262Be();
        C0763Wj c0763WjA07 = c0764Wk.A07(C1.A1Q);
        if (c0763WjA07 != null && (metadataA0F = C6.A0F(c0763WjA07, this.A0B)) != null) {
            c0262Be.A05(metadataA0F);
        }
        try {
            arrayListA05 = A05(c0764Wk, c0262Be, (this.A0E & 1) != 0);
        } catch (C0761Wg unused) {
            c0262Be = new C0262Be();
            arrayListA05 = A05(c0764Wk, c0262Be, true);
        }
        int size = arrayListA05.size();
        for (int r5 = 0; r5 < size; r5++) {
            CP cp = arrayListA05.get(r5);
            CM cm = cp.A03;
            CG cg = new CG(cm, cp, this.A09.AFx(r5, cm.A03));
            Format formatA0F = cm.A07.A0F(cp.A00 + 30);
            if (cm.A03 == 1) {
                if (c0262Be.A03()) {
                    formatA0F = formatA0F.A0G(c0262Be.A00, c0262Be.A01);
                }
                if (metadataA0F != null) {
                    formatA0F = formatA0F.A0J(metadataA0F);
                }
            }
            cg.A01.A5j(formatA0F);
            jMax = Math.max(jMax, cm.A04 != -9223372036854775807L ? cm.A04 : cp.A02);
            if (cm.A03 == 2 && trackCount == -1) {
                trackCount = arrayList.size();
            }
            arrayList.add(cg);
        }
        this.A02 = trackCount;
        this.A08 = jMax;
        CG[] cgArr = (CG[]) arrayList.toArray(new CG[arrayList.size()]);
        this.A0C = cgArr;
        this.A0D = A0G(cgArr);
        this.A09.A5T();
        this.A09.AEx(this);
    }

    public static boolean A0B(int r1) {
        return r1 == C1.A0k || r1 == C1.A1M || r1 == C1.A0e || r1 == C1.A0i || r1 == C1.A17 || r1 == C1.A0O;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    public static boolean A0C(int r4) {
        if (r4 != C1.A0d && r4 != C1.A0o) {
            int r3 = C1.A0W;
            String[] strArr = A0K;
            if (strArr[2].charAt(0) == strArr[4].charAt(0)) {
                throw new RuntimeException();
            }
            A0K[7] = "Lbfp0NvNFR61AEm901fhAiQEZdUAojSN";
            if (r4 != r3 && r4 != C1.A1B && r4 != C1.A1E && r4 != C1.A1C) {
                int r5 = C1.A0D;
                String[] strArr2 = A0K;
                if (strArr2[0].charAt(11) != strArr2[1].charAt(11)) {
                    String[] strArr3 = A0K;
                    strArr3[2] = "AcWpjtb96ZMDu8ZbPmw7y3S9ldwHNTMG";
                    strArr3[4] = "liNDCAzQcSMqwn5YpITrjlM20opaDBZf";
                    if (r4 != r5) {
                        if (r4 == C1.A0P && r4 != C1.A1A && r4 != C1.A1D && r4 != C1.A1F && r4 != C1.A18 && r4 != C1.A0C && r4 != C1.A1K && r4 != C1.A0V && r4 != C1.A1Q) {
                            return false;
                        }
                    }
                } else {
                    A0K[6] = "Et4fiiNPrE1ktHaAFcacRxoSMiMckR7G";
                    if (r4 != r5) {
                        if (r4 == C1.A0P) {
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    private boolean A0D(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            if (!interfaceC0259Bb.AEE(this.A0F.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0F.A0Y(0);
            this.A07 = this.A0F.A0M();
            this.A01 = this.A0F.A08();
        }
        long endPosition = this.A07;
        if (endPosition == 1) {
            interfaceC0259Bb.readFully(this.A0F.A00, 8, 8);
            int headerBytesRemaining = this.A00;
            this.A00 = headerBytesRemaining + 8;
            this.A07 = this.A0F.A0N();
        } else if (endPosition == 0) {
            long jA7B = interfaceC0259Bb.A7B();
            if (jA7B == -1 && !this.A0I.isEmpty()) {
                C0764Wk c0764WkPeek = this.A0I.peek();
                String[] strArr = A0K;
                if (strArr[0].charAt(11) != strArr[1].charAt(11)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0K;
                strArr2[2] = "Y6YGZv93ZuaTG8VKRMqoKTcHxa4CyU5s";
                strArr2[4] = "FFKbnBThmWx8ffVkKuWdFuDu950VBi9q";
                jA7B = c0764WkPeek.A00;
            }
            String[] strArr3 = A0K;
            if (strArr3[0].charAt(11) != strArr3[1].charAt(11)) {
                String[] strArr4 = A0K;
                strArr4[2] = "ugTmpqu3zmSn1kJoBPr5aOxqvcpaMzJE";
                strArr4[4] = "H3dhpZSJ1Chdl4exfdGGuKA1AJd0x5s1";
                if (jA7B != -1) {
                    this.A07 = (jA7B - interfaceC0259Bb.A7a()) + ((long) this.A00);
                }
            } else {
                String[] strArr5 = A0K;
                strArr5[5] = "kSEId9swLLOilCfe7rS6ohoMdmP2xe9n";
                strArr5[3] = "aRADAydnlpBl2XluL5U3tUuHw5s08YEm";
                if (jA7B != -1) {
                    this.A07 = (jA7B - interfaceC0259Bb.A7a()) + ((long) this.A00);
                }
            }
        }
        if (this.A07 >= this.A00) {
            if (A0B(this.A01)) {
                long jA7a = (interfaceC0259Bb.A7a() + this.A07) - ((long) this.A00);
                this.A0I.push(new C0764Wk(this.A01, jA7a));
                if (this.A07 == this.A00) {
                    A08(jA7a);
                } else {
                    A06();
                }
            } else if (A0C(this.A01)) {
                HI.A04(this.A00 == 8);
                HI.A04(this.A07 <= 2147483647L);
                this.A0A = new C0394Hh((int) this.A07);
                System.arraycopy(this.A0F.A00, 0, this.A0A.A00, 0, 8);
                this.A03 = 1;
            } else {
                this.A0A = null;
                this.A03 = 1;
            }
            return true;
        }
        throw new C02129d(A04(0, 48, 10));
    }

    private boolean A0E(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        long j = this.A07 - ((long) this.A00);
        long atomEndPosition = interfaceC0259Bb.A7a() + j;
        boolean z = false;
        C0394Hh c0394Hh = this.A0A;
        if (c0394Hh != null) {
            interfaceC0259Bb.readFully(c0394Hh.A00, this.A00, (int) j);
            if (this.A01 == C1.A0V) {
                this.A0B = A0F(this.A0A);
            } else if (!this.A0I.isEmpty()) {
                this.A0I.peek().A09(new C0763Wj(this.A01, this.A0A));
            }
        } else if (j < 262144) {
            interfaceC0259Bb.AFe((int) j);
        } else {
            long atomPayloadSize = interfaceC0259Bb.A7a();
            c0263Bh.A00 = atomPayloadSize + j;
            z = true;
        }
        A08(atomEndPosition);
        return z && this.A03 != 2;
    }

    public static boolean A0F(C0394Hh c0394Hh) {
        int r1;
        int majorBrand;
        c0394Hh.A0Y(8);
        int r2 = c0394Hh.A08();
        int majorBrand2 = A0M;
        if (r2 == majorBrand2) {
            return true;
        }
        c0394Hh.A0Z(4);
        do {
            int r3 = c0394Hh.A04();
            String[] strArr = A0K;
            String str = strArr[0];
            String str2 = strArr[1];
            int r4 = str.charAt(11);
            int majorBrand3 = str2.charAt(11);
            if (r4 != majorBrand3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[5] = "HZNBHqeXKlwJLRyY4R1ZazClo3jLxgS8";
            strArr2[3] = "ULnGw1bPzwMM6OF7GcjqoSbIBNnkFp5Y";
            if (r3 > 0) {
                r1 = c0394Hh.A08();
                majorBrand = A0M;
            } else {
                return false;
            }
        } while (r1 != majorBrand);
        return true;
    }

    public static long[][] A0G(CG[] cgArr) {
        long[][] jArr = new long[cgArr.length][];
        int[] r5 = new int[cgArr.length];
        long[] jArr2 = new long[cgArr.length];
        boolean[] tracksFinished = new boolean[cgArr.length];
        for (int r2 = 0; r2 < cgArr.length; r2++) {
            jArr[r2] = new long[cgArr[r2].A03.A01];
            jArr2[r2] = cgArr[r2].A03.A07[0];
        }
        long j = 0;
        int r3 = 0;
        while (true) {
            int length = cgArr.length;
            String[] strArr = A0K;
            if (strArr[0].charAt(11) != strArr[1].charAt(11)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[5] = "yJ2jD62HfH2jQTY3DSfm8DixkPqWTM6R";
            strArr2[3] = "ERCQlGdy7dAXpXma9fK0CLCiAFSx2az3";
            if (r3 < length) {
                long j2 = Long.MAX_VALUE;
                int minTimeTrackIndex = -1;
                for (int r1 = 0; r1 < cgArr.length; r1++) {
                    if (!tracksFinished[r1]) {
                        long minTimeUs = jArr2[r1];
                        if (minTimeUs <= j2) {
                            minTimeTrackIndex = r1;
                            j2 = jArr2[r1];
                        }
                    }
                }
                int r7 = r5[minTimeTrackIndex];
                jArr[minTimeTrackIndex][r7] = j;
                j += (long) cgArr[minTimeTrackIndex].A03.A05[r7];
                int r8 = r7 + 1;
                r5[minTimeTrackIndex] = r8;
                if (r8 < jArr[minTimeTrackIndex].length) {
                    jArr2[minTimeTrackIndex] = cgArr[minTimeTrackIndex].A03.A07[r8];
                } else {
                    tracksFinished[minTimeTrackIndex] = true;
                    r3++;
                }
            } else {
                return jArr;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final long A6k() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final Bi A7l(long j) {
        long j2;
        long jA03;
        int r9;
        CG[] cgArr = this.A0C;
        if (cgArr.length == 0) {
            return new Bi(C0265Bk.A03);
        }
        long j3 = -9223372036854775807L;
        long jA04 = -1;
        int r0 = this.A02;
        if (r0 != -1) {
            CP cp = cgArr[r0].A03;
            int r12 = A02(cp, j);
            if (r12 == -1) {
                return new Bi(C0265Bk.A03);
            }
            j2 = cp.A07[r12];
            jA03 = cp.A06[r12];
            if (j2 < j && r12 < cp.A01 - 1 && (r9 = cp.A01(j)) != -1 && r9 != r12) {
                j3 = cp.A07[r9];
                jA04 = cp.A06[r9];
            }
        } else {
            j2 = j;
            jA03 = Long.MAX_VALUE;
        }
        int secondSampleIndex = 0;
        while (true) {
            CG[] cgArr2 = this.A0C;
            if (secondSampleIndex >= cgArr2.length) {
                break;
            }
            if (secondSampleIndex != this.A02) {
                CP cp2 = cgArr2[secondSampleIndex].A03;
                jA03 = A03(cp2, j2, jA03);
                if (j3 != -9223372036854775807L) {
                    jA04 = A03(cp2, j3, jA04);
                }
            }
            secondSampleIndex++;
        }
        C0265Bk c0265Bk = new C0265Bk(j2, jA03);
        if (j3 == -9223372036854775807L) {
            return new Bi(c0265Bk);
        }
        return new Bi(c0265Bk, new C0265Bk(j3, jA04));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A09 = interfaceC0260Bc;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final boolean A95() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        while (true) {
            switch (this.A03) {
                case 0:
                    if (!A0D(interfaceC0259Bb)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    if (A0E(interfaceC0259Bb, c0263Bh)) {
                        return 1;
                    }
                    break;
                case 2:
                    return A01(interfaceC0259Bb, c0263Bh);
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        this.A0I.clear();
        this.A00 = 0;
        this.A06 = -1;
        this.A04 = 0;
        this.A05 = 0;
        if (j == 0) {
            A06();
        } else {
            if (this.A0C == null) {
                return;
            }
            A09(j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        return CK.A04(interfaceC0259Bb);
    }
}
