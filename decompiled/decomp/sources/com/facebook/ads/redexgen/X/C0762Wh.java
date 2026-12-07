package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0762Wh implements C3 {
    public static String[] A05 = {"YO3Mv", "DxVAQWWu8j9i6k1h5ZfxybzoYJdsy2xl", "vXk7alCMSJGdJNe2n8WQkC5NRefPTIq", "ZV", "S8Uid7BWM3mGwyARzsRqwPOCPslD34Eg", "BP", "k4eI01zMPbHAOvERg49f6jW6RoPQTjCj", "LVriLWZDKqqvbv6paz1EHGa9qDGzRuUD"};
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final C0394Hh A04;

    public C0762Wh(C0763Wj c0763Wj) {
        C0394Hh c0394Hh = c0763Wj.A00;
        this.A04 = c0394Hh;
        c0394Hh.A0Y(12);
        this.A02 = c0394Hh.A0H() & 255;
        this.A03 = c0394Hh.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.C3
    public final int A7g() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.C3
    public final boolean A8s() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C3
    public final int AEF() {
        int r1 = this.A02;
        if (r1 == 8) {
            return this.A04.A0E();
        }
        if (r1 == 16) {
            C0394Hh c0394Hh = this.A04;
            if (A05[4].charAt(8) == 'Z') {
                throw new RuntimeException();
            }
            A05[2] = "dItPwdgOkLJrEcAMKiFMJfVFB7ycDui";
            return c0394Hh.A0I();
        }
        int r2 = this.A01;
        this.A01 = r2 + 1;
        if (r2 % 2 == 0) {
            int r0 = this.A04.A0E();
            this.A00 = r0;
            return (r0 & 240) >> 4;
        }
        return this.A00 & 15;
    }
}
