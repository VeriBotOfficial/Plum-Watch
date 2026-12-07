package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BT implements InterfaceC0739Vg, InterfaceC0260Bc, InterfaceC0375Go<C0742Vk>, InterfaceC0378Gr, InterfaceC0331Es {
    public static byte[] A0c;
    public static String[] A0d = {"uM3", "HhtEoeszujhq2hqW803X6wAUFNr2yIvk", "llgRlYE2HHrDKVr9Tlv1gg4sawaKL", "gd26Zevc0BeMQVnsPvgEWj4kMHitbDqE", "B56DgxYfwXnRdFUWoxgY8ZwWxUmrPQlR", "o6X9hbG4Io42IRbcZylLcsRNIhbJFPRA", "SBfu1SOz9uKNnyoy8", "5PtJb97AhuhjIJJCziWFyl83Esr9CMYA"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public InterfaceC0264Bj A07;
    public InterfaceC0740Vh A08;
    public TrackGroupArray A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean[] A0L;
    public boolean[] A0M;
    public boolean[] A0N;
    public final int A0O;
    public final long A0P;
    public final Uri A0Q;
    public final ES A0S;
    public final ET A0T;
    public final C0322Ej A0U;
    public final GU A0V;
    public final InterfaceC0366Gc A0W;
    public final String A0b;
    public final V6 A0X = new V6(A07(0, 27, 27));
    public final HO A0Y = new HO();
    public final Runnable A0Z = new EQ(this);
    public final Runnable A0a = new ER(this);
    public final Handler A0R = new Handler();
    public int[] A0J = new int[0];
    public C0738Vf[] A0K = new C0738Vf[0];
    public long A06 = -9223372036854775807L;
    public long A05 = -1;
    public long A03 = -9223372036854775807L;

    public static String A07(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0c, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0c = new byte[]{78, 109, 99, 102, 103, 112, 56, 71, 122, 118, 112, 99, 97, 118, 109, 112, 79, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long AF1(GO[] goArr, boolean[] zArr, InterfaceC0332Et[] interfaceC0332EtArr, boolean[] zArr2, long j) {
        HI.A04(this.A0F);
        int r1 = this.A01;
        int r2 = 0;
        while (true) {
            int r4 = 0;
            if (r2 >= goArr.length) {
                boolean z = !this.A0I ? j == 0 : r1 != 0;
                for (int r6 = 0; r6 < goArr.length; r6++) {
                    if (interfaceC0332EtArr[r6] == null && goArr[r6] != null) {
                        GO go = goArr[r6];
                        HI.A04(go.length() == 1);
                        HI.A04(go.A75(0) == 0);
                        int r3 = this.A09.A00(go.A81());
                        HI.A04(!this.A0L[r3]);
                        this.A01++;
                        this.A0L[r3] = true;
                        interfaceC0332EtArr[r6] = new C0741Vj(this, r3);
                        zArr2[r6] = true;
                        if (!z) {
                            C0738Vf c0738Vf = this.A0K[r3];
                            c0738Vf.A0J();
                            z = c0738Vf.A0D(j, true, true) == -1 && c0738Vf.A0B() != 0;
                        }
                    }
                }
                if (this.A01 == 0) {
                    this.A0E = false;
                    this.A0D = false;
                    if (this.A0X.A08()) {
                        C0738Vf[] c0738VfArr = this.A0K;
                        int length = c0738VfArr.length;
                        while (r4 < length) {
                            c0738VfArr[r4].A0H();
                            r4++;
                        }
                        this.A0X.A05();
                    } else {
                        C0738Vf[] c0738VfArr2 = this.A0K;
                        int length2 = c0738VfArr2.length;
                        while (r4 < length2) {
                            c0738VfArr2[r4].A0I();
                            r4++;
                        }
                    }
                } else if (z) {
                    j = AF0(j);
                    for (int r5 = 0; r5 < interfaceC0332EtArr.length; r5++) {
                        if (interfaceC0332EtArr[r5] != null) {
                            zArr2[r5] = true;
                        }
                    }
                }
                this.A0I = true;
                return j;
            }
            InterfaceC0332Et interfaceC0332Et = interfaceC0332EtArr[r2];
            String[] strArr = A0d;
            if (strArr[4].charAt(19) == strArr[5].charAt(19)) {
                throw new RuntimeException();
            }
            A0d[2] = "mg4ta7ka0nUwB4FGZ9fOP";
            if (interfaceC0332Et != null && (goArr[r2] == null || !zArr[r2])) {
                int r7 = ((C0741Vj) interfaceC0332EtArr[r2]).A00;
                HI.A04(this.A0L[r7]);
                this.A01--;
                this.A0L[r7] = false;
                interfaceC0332EtArr[r2] = null;
            }
            r2++;
        }
    }

    static {
        A0B();
    }

    public BT(Uri uri, InterfaceC0366Gc interfaceC0366Gc, InterfaceC0258Ba[] interfaceC0258BaArr, int r8, C0322Ej c0322Ej, ET et, GU gu, String str, int r13) {
        this.A0Q = uri;
        this.A0W = interfaceC0366Gc;
        this.A0O = r8;
        this.A0U = c0322Ej;
        this.A0T = et;
        this.A0V = gu;
        this.A0b = str;
        this.A0P = r13;
        this.A0S = new ES(interfaceC0258BaArr, this);
        this.A00 = r8 == -1 ? 3 : r8;
        c0322Ej.A03();
    }

    private int A00() {
        int r4 = 0;
        for (C0738Vf c0738Vf : this.A0K) {
            int extractedSamplesCount = c0738Vf.A0C();
            r4 += extractedSamplesCount;
        }
        return r4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0375Go
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final int ABs(C0742Vk c0742Vk, long j, long j2, IOException iOException) {
        boolean isErrorFatal = A0N(iOException);
        this.A0U.A0H(c0742Vk.A03, 1, -1, null, 0, null, c0742Vk.A02, this.A03, j, j2, c0742Vk.A00, iOException, isErrorFatal);
        A0E(c0742Vk);
        if (isErrorFatal) {
            return 3;
        }
        int r4 = A00();
        boolean madeProgress = r4 > this.A02;
        if (A0L(c0742Vk, r4)) {
            return madeProgress ? 1 : 0;
        }
        return 2;
    }

    private long A02() {
        long jMax = Long.MIN_VALUE;
        for (C0738Vf c0738Vf : this.A0K) {
            long largestQueuedTimestampUs = c0738Vf.A0F();
            jMax = Math.max(jMax, largestQueuedTimestampUs);
        }
        return jMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A0G || this.A0F || this.A07 == null || !this.A0H) {
            return;
        }
        for (C0738Vf c0738Vf : this.A0K) {
            if (c0738Vf.A0G() == null) {
                return;
            }
        }
        this.A0Y.A01();
        int length = this.A0K.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        this.A0N = new boolean[length];
        this.A0L = new boolean[length];
        this.A0M = new boolean[length];
        this.A03 = this.A07.A6k();
        int i = 0;
        while (true) {
            boolean isAudioVideo = true;
            if (i >= length) {
                break;
            }
            Format formatA0G = this.A0K[i].A0G();
            trackGroupArr[i] = new TrackGroup(formatA0G);
            String str = formatA0G.A0O;
            if (!C0387Ha.A0B(str) && !C0387Ha.A09(str)) {
                isAudioVideo = false;
            }
            this.A0N[i] = isAudioVideo;
            this.A0A |= isAudioVideo;
            i++;
        }
        this.A09 = new TrackGroupArray(trackGroupArr);
        if (this.A0O == -1 && this.A05 == -1 && this.A07.A6k() == -9223372036854775807L) {
            String[] strArr = A0d;
            String str2 = strArr[4];
            String str3 = strArr[5];
            int r1 = str2.charAt(19);
            int trackCount = str3.charAt(19);
            if (r1 == trackCount) {
                throw new RuntimeException();
            }
            A0d[2] = "7a3gC0RfnKvRSexgB6r2d4KLSEZ";
            this.A00 = 6;
        }
        this.A0F = true;
        this.A0T.ACy(this.A03, this.A07.A95());
        this.A08.ACW(this);
    }

    private void A0A() {
        C0742Vk c0742Vk = new C0742Vk(this, this.A0Q, this.A0W, this.A0S, this.A0Y);
        if (this.A0F) {
            HI.A04(A0I());
            long j = this.A03;
            if (j != -9223372036854775807L && this.A06 >= j) {
                this.A0B = true;
                this.A06 = -9223372036854775807L;
                return;
            } else {
                c0742Vk.A04(this.A07.A7l(this.A06).A00.A00, this.A06);
                this.A06 = -9223372036854775807L;
            }
        }
        this.A02 = A00();
        this.A0U.A0E(c0742Vk.A03, 1, -1, null, 0, null, c0742Vk.A02, this.A03, this.A0X.A04(c0742Vk, this, this.A00));
    }

    private void A0C(int r9) {
        if (!this.A0M[r9]) {
            Format formatA01 = this.A09.A01(r9).A01(0);
            this.A0U.A06(C0387Ha.A01(formatA01.A0O), formatA01, 0, null, this.A04);
            boolean[] zArr = this.A0M;
            if (A0d[2].length() == 31) {
                throw new RuntimeException();
            }
            A0d[2] = "eh27oOHcwVOmHzYfi8kDTS";
            zArr[r9] = true;
        }
    }

    private void A0D(int r7) {
        if (this.A0E && this.A0N[r7] && !this.A0K[r7].A0M()) {
            String[] strArr = A0d;
            if (strArr[7].charAt(26) != strArr[1].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[6] = "sgNFiq5UDquEcD4Be";
            strArr2[0] = "0a9";
            this.A06 = 0L;
            this.A0E = false;
            this.A0D = true;
            this.A04 = 0L;
            this.A02 = 0;
            for (C0738Vf c0738Vf : this.A0K) {
                c0738Vf.A0I();
            }
            this.A08.AAx(this);
        }
    }

    private void A0E(C0742Vk c0742Vk) {
        if (this.A05 != -1) {
            return;
        }
        this.A05 = c0742Vk.A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0375Go
    /* JADX INFO: renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final void ABr(C0742Vk c0742Vk, long j, long j2) {
        long j3;
        if (this.A03 == -9223372036854775807L) {
            long jA02 = A02();
            if (jA02 == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = 10000 + jA02;
            }
            this.A03 = j3;
            this.A0T.ACy(j3, this.A07.A95());
        }
        this.A0U.A0G(c0742Vk.A03, 1, -1, null, 0, null, c0742Vk.A02, this.A03, j, j2, c0742Vk.A00);
        A0E(c0742Vk);
        this.A0B = true;
        this.A08.AAx(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0375Go
    /* JADX INFO: renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final void ABp(C0742Vk c0742Vk, long j, long j2, boolean z) {
        this.A0U.A0F(c0742Vk.A03, 1, -1, null, 0, null, c0742Vk.A02, this.A03, j, j2, c0742Vk.A00);
        if (!z) {
            A0E(c0742Vk);
            for (C0738Vf c0738Vf : this.A0K) {
                c0738Vf.A0I();
            }
            if (this.A01 > 0) {
                this.A08.AAx(this);
            }
        }
    }

    private boolean A0I() {
        return this.A06 != -9223372036854775807L;
    }

    private boolean A0J() {
        return this.A0D || A0I();
    }

    private boolean A0K(long j) {
        int length = this.A0K.length;
        int r5 = 0;
        while (true) {
            if (r5 >= length) {
                return true;
            }
            C0738Vf c0738Vf = this.A0K[r5];
            c0738Vf.A0J();
            int i = c0738Vf.A0D(j, true, false);
            boolean seekInsideQueue = i != -1;
            if (!seekInsideQueue) {
                if (!this.A0N[r5]) {
                    boolean z = this.A0A;
                    String[] strArr = A0d;
                    String str = strArr[4];
                    String str2 = strArr[5];
                    int i2 = str.charAt(19);
                    int trackCount = str2.charAt(19);
                    if (i2 == trackCount) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0d;
                    strArr2[7] = "iCn5X7g6PoYVWCe4GwpQYWYt9drfTGBT";
                    strArr2[1] = "IDd3eJ2NBG0wgz78gdspZyWtrcrofueQ";
                    if (!z) {
                    }
                }
                return false;
            }
            r5++;
        }
    }

    private boolean A0L(C0742Vk c0742Vk, int r9) {
        InterfaceC0264Bj interfaceC0264Bj;
        if (this.A05 != -1 || ((interfaceC0264Bj = this.A07) != null && interfaceC0264Bj.A6k() != -9223372036854775807L)) {
            this.A02 = r9;
            if (A0d[2].length() == 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0d;
            strArr[6] = "F1SGTXFlfQdsRtCv2";
            strArr[0] = "c29";
            return true;
        }
        if (this.A0F && !A0J()) {
            this.A0E = true;
            return false;
        }
        this.A0D = this.A0F;
        this.A04 = 0L;
        this.A02 = 0;
        for (C0738Vf c0738Vf : this.A0K) {
            c0738Vf.A0I();
        }
        c0742Vk.A04(0L, 0L);
        return true;
    }

    public static boolean A0N(IOException iOException) {
        return iOException instanceof C0736Vd;
    }

    public final int A0O(int r6, long j) {
        int r4;
        if (A0J()) {
            return 0;
        }
        C0738Vf c0738Vf = this.A0K[r6];
        if (this.A0B && j > c0738Vf.A0F()) {
            r4 = c0738Vf.A0A();
        } else {
            r4 = c0738Vf.A0D(j, true, true);
            String[] strArr = A0d;
            String str = strArr[4];
            String str2 = strArr[5];
            int skipCount = str.charAt(19);
            if (skipCount == str2.charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[6] = "NIYG9FQCzFZSe10IE";
            strArr2[0] = "6cN";
            if (r4 == -1) {
                r4 = 0;
            }
        }
        if (r4 > 0) {
            A0C(r6);
        } else {
            A0D(r6);
        }
        return r4;
    }

    public final int A0P(int r11, C9X c9x, XE xe, boolean z) {
        if (A0J()) {
            return -3;
        }
        int r1 = this.A0K[r11].A0E(c9x, xe, z, this.A0B, this.A04);
        if (r1 == -4) {
            A0C(r11);
        } else if (r1 == -3) {
            A0D(r11);
        }
        return r1;
    }

    public final void A0Q() throws IOException {
        this.A0X.A06(this.A00);
    }

    public final void A0R() {
        if (this.A0F) {
            for (C0738Vf c0738Vf : this.A0K) {
                c0738Vf.A0H();
            }
        }
        this.A0X.A07(this);
        this.A0R.removeCallbacksAndMessages(null);
        this.A08 = null;
        this.A0G = true;
        this.A0U.A04();
    }

    public final boolean A0S(int r2) {
        return !A0J() && (this.A0B || this.A0K[r2].A0M());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final boolean A4Q(long j) {
        if (this.A0B || this.A0E) {
            return false;
        }
        if (this.A0F && this.A01 == 0) {
            return false;
        }
        boolean zA02 = this.A0Y.A02();
        boolean continuedLoading = this.A0X.A08();
        if (!continuedLoading) {
            A0A();
            return true;
        }
        return zA02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void A55(long j, boolean z) {
        int length = this.A0K.length;
        for (int r2 = 0; r2 < length; r2++) {
            this.A0K[r2].A0K(j, z, this.A0L[r2]);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0260Bc
    public final void A5T() {
        this.A0H = true;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long A5s(long j, C02299v c02299v) {
        if (!this.A07.A95()) {
            return 0L;
        }
        Bi biA7l = this.A07.A7l(j);
        return C0409Hx.A0I(j, c02299v, biA7l.A00.A01, biA7l.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long A68() {
        long jA02;
        if (this.A0B) {
            return Long.MIN_VALUE;
        }
        if (A0I()) {
            long j = this.A06;
            String[] strArr = A0d;
            if (strArr[7].charAt(26) != strArr[1].charAt(26)) {
                throw new RuntimeException();
            }
            A0d[3] = "ld4wWqv9tK9nTvU7QEEl8vpde5wWqGSi";
            return j;
        }
        if (this.A0A) {
            jA02 = Long.MAX_VALUE;
            int i = this.A0K.length;
            for (int r4 = 0; r4 < i; r4++) {
                if (this.A0N[r4]) {
                    jA02 = Math.min(jA02, this.A0K[r4].A0F());
                }
            }
        } else {
            jA02 = A02();
        }
        if (jA02 == Long.MIN_VALUE) {
            return this.A04;
        }
        return jA02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long A7M() {
        if (this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        return A68();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final TrackGroupArray A82() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void AA3() throws IOException {
        A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0378Gr
    public final void ABw() {
        for (C0738Vf c0738Vf : this.A0K) {
            c0738Vf.A0I();
        }
        this.A0S.A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0331Es
    public final void ADI(Format format) {
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void ADu(InterfaceC0740Vh interfaceC0740Vh, long j) {
        this.A08 = interfaceC0740Vh;
        this.A0Y.A02();
        A0A();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long AED() {
        if (!this.A0C) {
            this.A0U.A05();
            this.A0C = true;
        }
        boolean z = this.A0D;
        String[] strArr = A0d;
        if (strArr[6].length() != strArr[0].length()) {
            A0d[2] = "";
            if (z && (this.A0B || A00() > this.A02)) {
                this.A0D = false;
                return this.A04;
            }
            String[] strArr2 = A0d;
            if (strArr2[7].charAt(26) == strArr2[1].charAt(26)) {
                String[] strArr3 = A0d;
                strArr3[4] = "a8TiTKBNhx8jXxPRrcAgh1BUcIw96G2f";
                strArr3[5] = "NHpS1UqcJuZi4hHtySMRiLK65X8yfSYb";
                return -9223372036854775807L;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void AEK(long j) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0260Bc
    public final void AEx(InterfaceC0264Bj interfaceC0264Bj) {
        this.A07 = interfaceC0264Bj;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long AF0(long j) {
        if (!this.A07.A95()) {
            j = 0;
        }
        this.A04 = j;
        this.A0D = false;
        if (!A0I()) {
            boolean zA0K = A0K(j);
            String[] strArr = A0d;
            if (strArr[4].charAt(19) == strArr[5].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[4] = "4t4h1X84Q9aXzP6i3O1IFqP61fZwJyic";
            strArr2[5] = "YchhDxV7HDCpyjRy2lVbypcIuIxdt4SR";
            if (zA0K) {
                return j;
            }
        }
        this.A0E = false;
        this.A06 = j;
        this.A0B = false;
        if (this.A0X.A08()) {
            this.A0X.A05();
        } else {
            for (C0738Vf c0738Vf : this.A0K) {
                c0738Vf.A0I();
            }
        }
        return j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0260Bc
    public final InterfaceC0267Bm AFx(int r5, int r6) {
        int length = this.A0K.length;
        for (int i = 0; i < length; i++) {
            int trackCount = this.A0J[i];
            if (trackCount == r5) {
                return this.A0K[i];
            }
        }
        C0738Vf c0738Vf = new C0738Vf(this.A0V);
        c0738Vf.A0L(this);
        int trackCount2 = length + 1;
        int[] r0 = Arrays.copyOf(this.A0J, trackCount2);
        this.A0J = r0;
        r0[length] = r5;
        int trackCount3 = length + 1;
        C0738Vf[] c0738VfArr = (C0738Vf[]) Arrays.copyOf(this.A0K, trackCount3);
        this.A0K = c0738VfArr;
        c0738VfArr[length] = c0738Vf;
        return c0738Vf;
    }
}
