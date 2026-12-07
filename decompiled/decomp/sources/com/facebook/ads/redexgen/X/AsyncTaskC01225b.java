package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AsyncTaskC01225b extends AsyncTask<C01245d, Void, Drawable> {
    public static byte[] A03;
    public static String[] A04 = {"1BJo9noXfKND6AuvSNdcB1V3GCwIAiOG", "Zj7TA2K", "dGMOiNue98uIHvh7voSV0LAZFWXYzfEv", "CcnxrNYo5kyWzKS3XGCDqe4PQiCtH", "knheqnusZFI0swerek9wKwEDBcdWqhKt", "XjDOSOe9Ixcmw73z7hfuGI1aFjWKj", "M2ugdIZCKbhB2vBaVocVLhBvD0BsDTY5", "metH7Y2aXkNKgtpuuGKiPWqQd6SU"};
    public final InterfaceC01235c A00;
    public final YA A01;
    public final boolean A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final Drawable A00(C01245d... c01245dArr) throws Throwable {
        if (!K0.A02(this) && c01245dArr != null) {
            try {
                if (c01245dArr.length >= 1) {
                    String str = c01245dArr[0].A01;
                    String str2 = c01245dArr[0].A00;
                    Bitmap bitmapA0N = null;
                    try {
                        bitmapA0N = new C6Q(this.A01).A0N(str, -1, -1);
                    } catch (Throwable th) {
                        this.A01.A07().A9M(A01(0, 7, 42), C01827x.A1V, new C01837y(th));
                    }
                    if (bitmapA0N != null) {
                        return UJ.A05(this.A01, bitmapA0N, this.A02, str2);
                    }
                    return null;
                }
            } catch (Throwable th2) {
                K0.A00(th2, this);
                return null;
            }
        }
        return null;
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{59, 57, 50, 57, 46, 53, 63};
    }

    static {
        A02();
    }

    public AsyncTaskC01225b(YA ya, InterfaceC01235c interfaceC01235c, boolean z) {
        this.A01 = ya;
        this.A00 = interfaceC01235c;
        this.A02 = z;
    }

    public /* synthetic */ AsyncTaskC01225b(YA ya, InterfaceC01235c interfaceC01235c, boolean z, YW yw) {
        this(ya, interfaceC01235c, z);
    }

    private final void A03(Drawable drawable) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.ABY(drawable);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Drawable doInBackground(C01245d[] c01245dArr) throws Throwable {
        if (K0.A02(this)) {
            return null;
        }
        try {
            return A00(c01245dArr);
        } catch (Throwable th) {
            K0.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Drawable drawable) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            A03(drawable);
        } catch (Throwable th) {
            K0.A00(th, this);
            String[] strArr = A04;
            if (strArr[0].charAt(5) != strArr[4].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[1] = "H4qVqfS";
            strArr2[7] = "3NPSPTmKkS9byZNXvPXu57LevjUG";
        }
    }
}
