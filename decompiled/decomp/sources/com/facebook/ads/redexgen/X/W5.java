package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W5 implements InterfaceC0258Ba {
    public static byte[] A0C;
    public static String[] A0D = {"1uxTk9uu8NGqb4bRD7SiE7", "Ssi3SEW4IwUGp9bqpG4lGM81x4BmU482", "xmiG4gye91jMk16VeYAf2JsNYB9ZLAXn", "P3M63oXZ4RlItM7d6tCP0FhU4UJB0VVm", "pvrI0I2hPgkxZ7mKqcVNCE", "IViSy7bNMMRqTObQqgQHZJ03ioQVAxI3", "AKSfxMAYbymYkKmkIHXjHayRWnu0Srjs", "XaZNcJans0E3GSdApjoK7oUba6xaED3H"};
    public static final InterfaceC0261Bd A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public int A00;
    public int A01;
    public InterfaceC0260Bc A02;
    public InterfaceC0289Cv A03;
    public boolean A04;
    public final int A05;
    public final SparseArray<InterfaceC0289Cv> A06;
    public final SparseBooleanArray A07;
    public final SparseIntArray A08;
    public final InterfaceC0287Ct A09;
    public final C0394Hh A0A;
    public final List<C0405Ht> A0B;

    public static String A0D(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        A0C = new byte[]{-64, -62, -84, -78, -106, -76, -63, -63, -62, -57, 115, -71, -68, -63, -73, 115, -58, -52, -63, -74, 115, -75, -52, -57, -72, -127, 115, -96, -62, -58, -57, 115, -65, -68, -66, -72, -65, -52, 115, -63, -62, -57, 115, -76, 115, -89, -59, -76, -63, -58, -61, -62, -59, -57, 115, -90, -57, -59, -72, -76, -64, -127, 115, 111, 113, 97, -53, -56, -39, -58};
    }

    static {
        A0G();
        A0E = new W8();
        A0F = C0409Hx.A08(A0D(0, 4, 102));
        A0G = C0409Hx.A08(A0D(62, 4, 21));
        A0H = C0409Hx.A08(A0D(66, 4, 106));
    }

    public W5() {
        this(0);
    }

    public W5(int r2) {
        this(1, r2);
    }

    public W5(int r5, int r6) {
        this(r5, new C0405Ht(0L), new WM(r6));
    }

    public W5(int r4, C0405Ht c0405Ht, InterfaceC0287Ct interfaceC0287Ct) {
        this.A09 = (InterfaceC0287Ct) HI.A01(interfaceC0287Ct);
        this.A05 = r4;
        if (r4 == 1 || r4 == 2) {
            this.A0B = Collections.singletonList(c0405Ht);
        } else {
            ArrayList arrayList = new ArrayList();
            this.A0B = arrayList;
            arrayList.add(c0405Ht);
        }
        this.A0A = new C0394Hh(new byte[9400], 0);
        this.A07 = new SparseBooleanArray();
        this.A06 = new SparseArray<>();
        this.A08 = new SparseIntArray();
        A0F();
    }

    public static /* synthetic */ int A01(W5 w5) {
        int r1 = w5.A01;
        w5.A01 = r1 + 1;
        return r1;
    }

    private void A0F() {
        this.A07.clear();
        this.A06.clear();
        SparseArray<InterfaceC0289Cv> sparseArrayA4a = this.A09.A4a();
        int size = sparseArrayA4a.size();
        for (int r3 = 0; r3 < size; r3++) {
            SparseArray<InterfaceC0289Cv> sparseArray = this.A06;
            int initialPayloadReadersSize = sparseArrayA4a.keyAt(r3);
            sparseArray.put(initialPayloadReadersSize, sparseArrayA4a.valueAt(r3));
        }
        this.A06.put(0, new WA(new W7(this)));
        this.A03 = null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A02 = interfaceC0260Bc;
        interfaceC0260Bc.AEx(new X0(-9223372036854775807L));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:47:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c A[PHI: r8
  0x013c: PHI (r8v5 'continuityCounter' int) = (r8v2 'continuityCounter' int), (r8v6 'continuityCounter' int) binds: [B:65:0x0167, B:53:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a A[PHI: r8
  0x016a: PHI (r8v3 'continuityCounter' int) = (r8v2 'continuityCounter' int), (r8v6 'continuityCounter' int) binds: [B:65:0x0167, B:53:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0190  */
    /* JADX WARN: Code duplicated, block: B:79:0x0195  */
    /* JADX WARN: Code duplicated, block: B:82:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0057 A[EDGE_INSN: B:84:0x0057->B:12:0x0057 BREAK  A[LOOP:0: B:10:0x0042->B:24:0x00a6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x011c, please report this as an issue */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        int r4;
        int position;
        int limit;
        int previousCounter;
        int pid;
        boolean z;
        int r8;
        int continuityCounter;
        boolean payloadUnitStartIndicator;
        boolean payloadExists;
        InterfaceC0289Cv interfaceC0289Cv;
        int endOfPacket;
        int r1;
        C0394Hh c0394Hh;
        int r5;
        String[] strArr;
        int r2;
        int r0;
        byte[] bArr = this.A0A.A00;
        if (9400 - this.A0A.A06() < 188) {
            C0394Hh c0394Hh2 = this.A0A;
            String[] strArr2 = A0D;
            if (strArr2[6].charAt(6) != strArr2[5].charAt(6)) {
                A0D[2] = "ymaFHNFZf9gck8KWGcKKw0IXvc03QQI3";
                int r3 = c0394Hh2.A04();
                if (r3 > 0) {
                    System.arraycopy(bArr, this.A0A.A06(), bArr, 0, r3);
                }
                this.A0A.A0b(bArr, r3);
                while (true) {
                    r4 = this.A0A.A04();
                    if (A0D[3].charAt(10) != 'l') {
                        break;
                    }
                    String[] strArr3 = A0D;
                    strArr3[7] = "MGe5GBh04RQe2KloppfecB6ZEIGbEoYE";
                    strArr3[1] = "8AA3i6ilZVOjG9C6pEzYz1yKwgxBoNn5";
                    if (r4 < 188) {
                        r5 = this.A0A.A07();
                        strArr = A0D;
                        if (strArr[6].charAt(6) != strArr[5].charAt(6)) {
                            A0D[2] = "eAgKulLwfpKF0SfrtEP0OqsbKpe9pzNg";
                            r2 = interfaceC0259Bb.read(bArr, r5, 9400 - r5);
                            r0 = -1;
                            if (r2 == -1) {
                                return r0;
                            }
                            this.A0A.A0X(r5 + r2);
                        } else {
                            A0D[2] = "ccJ4V0ZamX9fhOj5uoAuEbTRuDAY2nBM";
                            r2 = interfaceC0259Bb.read(bArr, r5, 9400 - r5);
                            r0 = -1;
                            if (r2 == -1) {
                                return r0;
                            }
                            this.A0A.A0X(r5 + r2);
                        }
                    } else {
                        position = this.A0A.A07();
                        limit = this.A0A.A06();
                        while (limit < position && bArr[limit] != 71) {
                            limit++;
                        }
                        this.A0A.A0Y(limit);
                        previousCounter = limit + 188;
                        if (previousCounter > position) {
                            int r6 = this.A00 + (limit - limit);
                            this.A00 = r6;
                            if (this.A05 == 2 || r6 <= 376) {
                                return 0;
                            }
                            throw new C02129d(A0D(4, 58, 58));
                        }
                        this.A00 = 0;
                        pid = this.A0A.A08();
                        if ((8388608 & pid) != 0) {
                            c0394Hh = this.A0A;
                            if (A0D[2].charAt(24) != 'y') {
                                throw new RuntimeException();
                            }
                            A0D[2] = "qLJ3C4wpvTds0ZGN514bh2BsPTU2CCIl";
                            c0394Hh.A0Y(previousCounter);
                            return 0;
                        }
                        if ((4194304 & pid) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r8 = 2096896 & pid;
                        if (A0D[3].charAt(10) != 'l') {
                            continuityCounter = r8 >> 8;
                            if ((pid & 32) != 0) {
                                payloadUnitStartIndicator = true;
                            } else {
                                payloadUnitStartIndicator = false;
                            }
                        } else {
                            String[] strArr4 = A0D;
                            strArr4[6] = "UZBxTRohCkbmbL8TgZyccBrw6EXqioJ8";
                            strArr4[5] = "skRCCiBSOhxOXswyaciW8E5zJph5e4sW";
                            continuityCounter = r8 >> 8;
                            if ((pid & 32) != 0) {
                                payloadUnitStartIndicator = true;
                            } else {
                                payloadUnitStartIndicator = false;
                            }
                        }
                        payloadExists = (pid & 16) != 0;
                        if (payloadExists) {
                            interfaceC0289Cv = this.A06.get(continuityCounter);
                        } else {
                            interfaceC0289Cv = null;
                        }
                        if (interfaceC0289Cv == null) {
                            if (this.A05 != 2) {
                                endOfPacket = pid & 15;
                                r1 = this.A08.get(continuityCounter, endOfPacket - 1);
                                this.A08.put(continuityCounter, endOfPacket);
                                if (r1 == endOfPacket) {
                                    this.A0A.A0Y(previousCounter);
                                    return 0;
                                }
                                if (endOfPacket != ((r1 + 1) & 15)) {
                                    interfaceC0289Cv.AEv();
                                }
                            }
                            if (payloadUnitStartIndicator) {
                                this.A0A.A0Z(this.A0A.A0E());
                            }
                            this.A0A.A0X(previousCounter);
                            interfaceC0289Cv.A4P(this.A0A, z);
                            this.A0A.A0X(position);
                            this.A0A.A0Y(previousCounter);
                            return 0;
                        }
                        this.A0A.A0Y(previousCounter);
                        return 0;
                    }
                }
            }
        } else {
            while (true) {
                r4 = this.A0A.A04();
                if (A0D[3].charAt(10) != 'l') {
                    break;
                    break;
                }
                String[] strArr5 = A0D;
                strArr5[7] = "MGe5GBh04RQe2KloppfecB6ZEIGbEoYE";
                strArr5[1] = "8AA3i6ilZVOjG9C6pEzYz1yKwgxBoNn5";
                if (r4 < 188) {
                    r5 = this.A0A.A07();
                    strArr = A0D;
                    if (strArr[6].charAt(6) != strArr[5].charAt(6)) {
                        A0D[2] = "eAgKulLwfpKF0SfrtEP0OqsbKpe9pzNg";
                        r2 = interfaceC0259Bb.read(bArr, r5, 9400 - r5);
                        r0 = -1;
                        if (r2 == -1) {
                            return r0;
                        }
                        this.A0A.A0X(r5 + r2);
                    } else {
                        A0D[2] = "ccJ4V0ZamX9fhOj5uoAuEbTRuDAY2nBM";
                        r2 = interfaceC0259Bb.read(bArr, r5, 9400 - r5);
                        r0 = -1;
                        if (r2 == -1) {
                            return r0;
                        }
                        this.A0A.A0X(r5 + r2);
                    }
                } else {
                    position = this.A0A.A07();
                    limit = this.A0A.A06();
                    while (limit < position) {
                        limit++;
                    }
                    this.A0A.A0Y(limit);
                    previousCounter = limit + 188;
                    if (previousCounter > position) {
                        int r7 = this.A00 + (limit - limit);
                        this.A00 = r7;
                        if (this.A05 == 2) {
                        }
                        return 0;
                    }
                    this.A00 = 0;
                    pid = this.A0A.A08();
                    if ((8388608 & pid) != 0) {
                        c0394Hh = this.A0A;
                        if (A0D[2].charAt(24) != 'y') {
                            throw new RuntimeException();
                        }
                        A0D[2] = "qLJ3C4wpvTds0ZGN514bh2BsPTU2CCIl";
                        c0394Hh.A0Y(previousCounter);
                        return 0;
                    }
                    if ((4194304 & pid) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r8 = 2096896 & pid;
                    if (A0D[3].charAt(10) != 'l') {
                        continuityCounter = r8 >> 8;
                        if ((pid & 32) != 0) {
                            payloadUnitStartIndicator = true;
                        } else {
                            payloadUnitStartIndicator = false;
                        }
                    } else {
                        String[] strArr6 = A0D;
                        strArr6[6] = "UZBxTRohCkbmbL8TgZyccBrw6EXqioJ8";
                        strArr6[5] = "skRCCiBSOhxOXswyaciW8E5zJph5e4sW";
                        continuityCounter = r8 >> 8;
                        if ((pid & 32) != 0) {
                            payloadUnitStartIndicator = true;
                        } else {
                            payloadUnitStartIndicator = false;
                        }
                    }
                    if ((pid & 16) != 0) {
                    }
                    if (payloadExists) {
                        interfaceC0289Cv = this.A06.get(continuityCounter);
                    } else {
                        interfaceC0289Cv = null;
                    }
                    if (interfaceC0289Cv == null) {
                        if (this.A05 != 2) {
                            endOfPacket = pid & 15;
                            r1 = this.A08.get(continuityCounter, endOfPacket - 1);
                            this.A08.put(continuityCounter, endOfPacket);
                            if (r1 == endOfPacket) {
                                this.A0A.A0Y(previousCounter);
                                return 0;
                            }
                            if (endOfPacket != ((r1 + 1) & 15)) {
                                interfaceC0289Cv.AEv();
                            }
                        }
                        if (payloadUnitStartIndicator) {
                            this.A0A.A0Z(this.A0A.A0E());
                        }
                        this.A0A.A0X(previousCounter);
                        interfaceC0289Cv.A4P(this.A0A, z);
                        this.A0A.A0X(position);
                        this.A0A.A0Y(previousCounter);
                        return 0;
                    }
                    this.A0A.A0Y(previousCounter);
                    return 0;
                }
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        int size = this.A0B.size();
        for (int i = 0; i < size; i++) {
            this.A0B.get(i).A08();
        }
        this.A0A.A0V();
        this.A08.clear();
        A0F();
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        byte[] bArr = this.A0A.A00;
        interfaceC0259Bb.ADl(bArr, 0, 940);
        for (int i = 0; i < 188; i++) {
            int r2 = 0;
            while (true) {
                if (r2 == 5) {
                    interfaceC0259Bb.AFe(i);
                    return true;
                }
                int j = bArr[(r2 * 188) + i];
                if (j != 71) {
                    break;
                }
                r2++;
            }
        }
        return false;
    }
}
