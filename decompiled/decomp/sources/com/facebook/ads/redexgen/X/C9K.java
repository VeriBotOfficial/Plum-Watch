package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9K extends Exception {
    public final int A00;
    public final int A01;

    public C9K(int r1, String str, Throwable th, int r4) {
        super(str, th);
        this.A01 = r1;
        this.A00 = r4;
    }

    public static C9K A00(IOException iOException) {
        return new C9K(0, null, iOException, -1);
    }

    public static C9K A01(Exception exc, int r4) {
        return new C9K(1, null, exc, r4);
    }

    public static C9K A02(RuntimeException runtimeException) {
        return new C9K(2, null, runtimeException, -1);
    }
}
