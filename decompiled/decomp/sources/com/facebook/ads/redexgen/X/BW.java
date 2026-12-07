package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BW implements InterfaceC0739Vg, InterfaceC0740Vh {
    public static String[] A06 = {"ZtwyXb21lqsDJdKT2ajh9JxAXgW69QuB", "FrcJuXyaSLrnc8pAXv2TAxnFyZgF4qHK", "0iGJizGlWH9", "qhteMkWWDojgH5n0mIn7zojGTGtfRfRL", "S4vRLIoihFPQ", "xoDrhUfozcoi1lbYtymgci4hovtTAG3t", "yhmtadr4WKeMx7Xbvtz69UkymvwaYHjB", "iiLQKF6aVsd0mv8Gzt0Boeru5TAZQ446"};
    public long A00;
    public long A01;
    public long A02;
    public InterfaceC0740Vh A03;
    public C0744Vm[] A04 = new C0744Vm[0];
    public final InterfaceC0739Vg A05;

    public BW(InterfaceC0739Vg interfaceC0739Vg, boolean z, long j, long j2) {
        this.A05 = interfaceC0739Vg;
        this.A02 = z ? j : -9223372036854775807L;
        this.A01 = j;
        this.A00 = j2;
    }

    private C02299v A00(long j, C02299v c02299v) {
        long toleranceBeforeUs = C0409Hx.A0E(c02299v.A01, 0L, j - this.A01);
        long j2 = c02299v.A00;
        long j3 = this.A00;
        long jA0E = C0409Hx.A0E(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (toleranceBeforeUs == c02299v.A01 && jA0E == c02299v.A00) {
            return c02299v;
        }
        return new C02299v(toleranceBeforeUs, jA0E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0333Eu
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void AAx(InterfaceC0739Vg interfaceC0739Vg) {
        this.A03.AAx(this);
    }

    public static boolean A02(long j, GO[] goArr) {
        if (j != 0) {
            for (GO go : goArr) {
                if (go != null && !C0387Ha.A09(go.A7m().A0O)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A03() {
        return this.A02 != -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final boolean A4Q(long j) {
        return this.A05.A4Q(j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void A55(long j, boolean z) {
        this.A05.A55(j, z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long A5s(long j, C02299v c02299v) {
        long j2 = this.A01;
        if (j == j2) {
            return j2;
        }
        return this.A05.A5s(j, A00(j, c02299v));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long A68() {
        long jA68 = this.A05.A68();
        if (jA68 != Long.MIN_VALUE) {
            long j = this.A00;
            if (j != Long.MIN_VALUE) {
                if (A06[2].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "DtDan6JMsc2D9dL8KrRs9GVt0cLu7T4O";
                if (jA68 >= j) {
                }
            }
            return jA68;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long A7M() {
        long jA7M = this.A05.A7M();
        if (jA7M != Long.MIN_VALUE) {
            long j = this.A00;
            if (j == Long.MIN_VALUE || jA7M < j) {
                return jA7M;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final TrackGroupArray A82() {
        return this.A05.A82();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void AA3() throws IOException {
        this.A05.AA3();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0740Vh
    public final void ACW(InterfaceC0739Vg interfaceC0739Vg) {
        this.A03.ACW(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void ADu(InterfaceC0740Vh interfaceC0740Vh, long j) {
        this.A03 = interfaceC0740Vh;
        this.A05.ADu(this, j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long AED() {
        if (A03()) {
            long childDiscontinuityUs = this.A02;
            if (A06[4].length() != 12) {
                throw new RuntimeException();
            }
            A06[6] = "LhyfL76jA11YYofpKqTom8Rw5oMGbfG9";
            this.A02 = -9223372036854775807L;
            long initialDiscontinuityUs = AED();
            return initialDiscontinuityUs != -9223372036854775807L ? initialDiscontinuityUs : childDiscontinuityUs;
        }
        long jAED = this.A05.AED();
        if (jAED == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        HI.A04(jAED >= this.A01);
        long discontinuityUs = this.A00;
        if (discontinuityUs != Long.MIN_VALUE && jAED > discontinuityUs) {
            z = false;
        }
        HI.A04(z);
        return jAED;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final void AEK(long j) {
        this.A05.AEK(j);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long AF0(long j) {
        this.A02 = -9223372036854775807L;
        boolean z = false;
        for (C0744Vm c0744Vm : this.A04) {
            if (c0744Vm != null) {
                c0744Vm.A00();
            }
        }
        long jAF0 = this.A05.AF0(j);
        if (jAF0 == j) {
            z = true;
        } else if (jAF0 >= this.A01) {
            long j2 = this.A00;
            if (j2 == Long.MIN_VALUE) {
                z = true;
            } else {
                if (A06[0].charAt(28) != '9') {
                    throw new RuntimeException();
                }
                A06[2] = "Q";
                if (jAF0 <= j2) {
                    z = true;
                }
            }
        }
        HI.A04(z);
        return jAF0;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Vg
    public final long AF1(GO[] goArr, boolean[] zArr, InterfaceC0332Et[] interfaceC0332EtArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.A04 = new C0744Vm[interfaceC0332EtArr.length];
        InterfaceC0332Et[] interfaceC0332EtArr2 = new InterfaceC0332Et[interfaceC0332EtArr.length];
        int r2 = 0;
        while (true) {
            InterfaceC0332Et interfaceC0332Et = null;
            if (r2 >= interfaceC0332EtArr.length) {
                break;
            }
            C0744Vm[] c0744VmArr = this.A04;
            C0744Vm c0744Vm = (C0744Vm) interfaceC0332EtArr[r2];
            c0744VmArr[r2] = c0744Vm;
            if (c0744Vm != null) {
                interfaceC0332Et = c0744Vm.A01;
            }
            interfaceC0332EtArr2[r2] = interfaceC0332Et;
            r2++;
        }
        long jAF1 = this.A05.AF1(goArr, zArr, interfaceC0332EtArr2, zArr2, j);
        if (A03()) {
            long j3 = this.A01;
            if (j == j3 && A02(j3, goArr)) {
                j2 = jAF1;
            } else {
                j2 = -9223372036854775807L;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        this.A02 = j2;
        if (jAF1 != j) {
            if (jAF1 >= this.A01) {
                long enablePositionUs = this.A00;
                z = enablePositionUs == Long.MIN_VALUE || jAF1 <= enablePositionUs;
            }
        }
        HI.A04(z);
        for (int r5 = 0; r5 < interfaceC0332EtArr.length; r5++) {
            if (interfaceC0332EtArr2[r5] == null) {
                InterfaceC0332Et[] childStreams = this.A04;
                childStreams[r5] = null;
            } else if (interfaceC0332EtArr[r5] == null || this.A04[r5].A01 != interfaceC0332EtArr2[r5]) {
                this.A04[r5] = new C0744Vm(this, interfaceC0332EtArr2[r5]);
            }
            InterfaceC0332Et[] childStreams2 = this.A04;
            interfaceC0332EtArr[r5] = childStreams2[r5];
        }
        return jAF1;
    }
}
