package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02099a {
    public static byte[] A0F;
    public long A00;
    public C02099a A01;
    public C02109b A02;
    public TrackGroupArray A03;
    public GS A04;
    public boolean A05;
    public boolean A06;
    public GS A07;
    public final InterfaceC0739Vg A08;
    public final Object A09;
    public final InterfaceC0332Et[] A0A;
    public final boolean[] A0B;
    public final EY A0C;
    public final GR A0D;
    public final InterfaceC02269s[] A0E;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 30);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0F = new byte[]{79, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102, 74, 109, 110, 102, 103, 112, 81, 100, 115, 104, 110, 101, 33, 115, 100, 109, 100, 96, 114, 100, 33, 103, 96, 104, 109, 100, 101, 47};
    }

    public C02099a(InterfaceC02269s[] interfaceC02269sArr, long j, GR gr, GU gu, EY ey, Object obj, C02109b c02109b) {
        this.A0E = interfaceC02269sArr;
        this.A00 = j - c02109b.A03;
        this.A0D = gr;
        this.A0C = ey;
        this.A09 = HI.A01(obj);
        this.A02 = c02109b;
        this.A0A = new InterfaceC0332Et[interfaceC02269sArr.length];
        this.A0B = new boolean[interfaceC02269sArr.length];
        InterfaceC0739Vg interfaceC0739VgA4g = ey.A4g(c02109b.A04, gu);
        this.A08 = c02109b.A02 != Long.MIN_VALUE ? new BW(interfaceC0739VgA4g, true, 0L, c02109b.A02) : interfaceC0739VgA4g;
    }

    private void A02(GS gs) {
        for (int r2 = 0; r2 < i; r2++) {
            boolean rendererEnabled = gs.A00(r2);
            GO goA00 = gs.A01.A00(r2);
            if (rendererEnabled && goA00 != null) {
                goA00.A5P();
            }
        }
    }

    private void A03(GS gs) {
        GS gs2 = this.A07;
        this.A07 = gs;
        if (gs != null) {
            A02(gs);
        }
    }

    private void A04(InterfaceC0332Et[] interfaceC0332EtArr) {
        int r2 = 0;
        while (true) {
            InterfaceC02269s[] interfaceC02269sArr = this.A0E;
            int i = interfaceC02269sArr.length;
            if (r2 < i) {
                if (interfaceC02269sArr[r2].A83() == 5 && this.A04.A00(r2)) {
                    interfaceC0332EtArr[r2] = new C0743Vl();
                }
                r2++;
            } else {
                return;
            }
        }
    }

    private void A05(InterfaceC0332Et[] interfaceC0332EtArr) {
        int r2 = 0;
        while (true) {
            InterfaceC02269s[] interfaceC02269sArr = this.A0E;
            int i = interfaceC02269sArr.length;
            if (r2 < i) {
                if (interfaceC02269sArr[r2].A83() == 5) {
                    interfaceC0332EtArr[r2] = null;
                }
                r2++;
            } else {
                return;
            }
        }
    }

    public final long A06() {
        if (this.A06) {
            return this.A08.A7M();
        }
        return 0L;
    }

    public final long A07() {
        return this.A00;
    }

    public final long A08(long j) {
        return j - A07();
    }

    public final long A09(long j) {
        return A07() + j;
    }

    public final long A0A(long j, boolean z) {
        return A0B(j, z, new boolean[this.A0E.length]);
    }

    public final long A0B(long j, boolean z, boolean[] zArr) {
        int r4 = 0;
        while (true) {
            int i = this.A04.A00;
            boolean z2 = false;
            if (r4 >= i) {
                break;
            }
            boolean[] zArr2 = this.A0B;
            if (!z && this.A04.A02(this.A07, r4)) {
                z2 = true;
            }
            zArr2[r4] = z2;
            r4++;
        }
        A05(this.A0A);
        A03(this.A04);
        GP gp = this.A04.A01;
        long jAF1 = this.A08.AF1(gp.A01(), this.A0B, this.A0A, zArr, j);
        A04(this.A0A);
        this.A05 = false;
        int r5 = 0;
        while (true) {
            InterfaceC0332Et[] interfaceC0332EtArr = this.A0A;
            if (r5 < interfaceC0332EtArr.length) {
                if (interfaceC0332EtArr[r5] != null) {
                    HI.A04(this.A04.A00(r5));
                    int i2 = this.A0E[r5].A83();
                    if (i2 != 5) {
                        this.A05 = true;
                    }
                } else {
                    HI.A04(gp.A00(r5) == null);
                }
                r5++;
            } else {
                return jAF1;
            }
        }
    }

    public final long A0C(boolean z) {
        if (!this.A06) {
            return this.A02.A03;
        }
        long jA68 = this.A08.A68();
        if (jA68 == Long.MIN_VALUE && z) {
            return this.A02.A01;
        }
        return jA68;
    }

    public final void A0D() {
        A03(null);
        try {
            if (this.A02.A02 != Long.MIN_VALUE) {
                this.A0C.AET(((BW) this.A08).A05);
            } else {
                this.A0C.AET(this.A08);
            }
        } catch (RuntimeException e) {
            Log.e(A00(0, 17, 28), A00(17, 22, 31), e);
        }
    }

    public final void A0E(float f) throws C9K {
        this.A06 = true;
        this.A03 = this.A08.A82();
        A0I(f);
        long jA0A = A0A(this.A02.A03, false);
        long j = this.A00;
        long newStartPositionUs = this.A02.A03;
        this.A00 = j + (newStartPositionUs - jA0A);
        this.A02 = this.A02.A01(jA0A);
    }

    public final void A0F(long j) {
        this.A08.A4Q(A08(j));
    }

    public final void A0G(long j) {
        if (this.A06) {
            this.A08.AEK(A08(j));
        }
    }

    public final boolean A0H() {
        return this.A06 && (!this.A05 || this.A08.A68() == Long.MIN_VALUE);
    }

    public final boolean A0I(float f) throws C9K {
        GS gsA0T = this.A0D.A0T(this.A0E, this.A03);
        GS selectorResult = this.A07;
        if (gsA0T.A01(selectorResult)) {
            return false;
        }
        this.A04 = gsA0T;
        for (GO go : gsA0T.A01.A01()) {
            if (go != null) {
                go.ACP(f);
            }
        }
        return true;
    }
}
