package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CO {
    public static String[] A0J = {"Hx", "VutN6lGbTtI", "", "qYQ0MvWUv8Y", "S03PbS7CBB7Qa9LNqne809kWTfsCcOYT", "wkl2QKty73uWRgng3ylrY2sBCsabW7qE", "iu4lxNjBwDGgTbBIaWVT9T7j7cQi6zNN", "a5Fde8I7YqGVonU3ugZgHcMmcsmCDOtB"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public C7 A07;
    public CN A08;
    public C0394Hh A09;
    public boolean A0A;
    public boolean A0B;
    public int[] A0C;
    public int[] A0D;
    public int[] A0E;
    public long[] A0F;
    public long[] A0G;
    public boolean[] A0H;
    public boolean[] A0I;

    public final long A00(int r5) {
        return this.A0F[r5] + ((long) this.A0C[r5]);
    }

    public final void A01() {
        this.A02 = 0;
        this.A06 = 0L;
        this.A0A = false;
        this.A0B = false;
        this.A08 = null;
    }

    public final void A02(int r2) {
        C0394Hh c0394Hh = this.A09;
        if (c0394Hh == null || c0394Hh.A07() < r2) {
            this.A09 = new C0394Hh(r2);
        }
        this.A01 = r2;
        this.A0A = true;
        this.A0B = true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    public final void A03(int r5, int r6) {
        int[] r0;
        int r3;
        this.A02 = r5;
        this.A00 = r6;
        int[] r1 = this.A0E;
        if (r1 == null || r1.length < r5) {
            long[] jArr = new long[r5];
            if (A0J[2].length() == 0) {
                String[] strArr = A0J;
                strArr[4] = "ZgUWYZPBUUH4f5IflhoFXt9Z2beMZ7L4";
                strArr[5] = "VeOPEMocQkhcG8xqDUtsqj4H6GWeaBG3";
                this.A0G = jArr;
                this.A0E = new int[r5];
                r0 = this.A0D;
                if (r0 != null || r0.length < r6) {
                    r3 = (r6 * 125) / 100;
                    this.A0D = new int[r3];
                    if (A0J[0].length() == 2) {
                        A0J[1] = "QhoZMJVE40X";
                        this.A0C = new int[r3];
                        this.A0F = new long[r3];
                        this.A0I = new boolean[r3];
                        this.A0H = new boolean[r3];
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            r0 = this.A0D;
            if (r0 != null) {
            }
            r3 = (r6 * 125) / 100;
            this.A0D = new int[r3];
            if (A0J[0].length() == 2) {
                A0J[1] = "QhoZMJVE40X";
                this.A0C = new int[r3];
                this.A0F = new long[r3];
                this.A0I = new boolean[r3];
                this.A0H = new boolean[r3];
                return;
            }
        }
        throw new RuntimeException();
    }

    public final void A04(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        interfaceC0259Bb.readFully(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }

    public final void A05(C0394Hh c0394Hh) {
        c0394Hh.A0c(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }
}
