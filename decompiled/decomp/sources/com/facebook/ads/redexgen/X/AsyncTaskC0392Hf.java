package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC0392Hf extends AsyncTask<AbstractC0626Qt, Void, InterfaceC0614Qg> implements InterfaceC0623Qq {
    public static byte[] A04;
    public Qi A00;
    public HR A01;
    public Exception A02;
    public Executor A03;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final InterfaceC0614Qg A00(AbstractC0626Qt... abstractC0626QtArr) throws Throwable {
        if (K0.A02(this)) {
            return null;
        }
        try {
            if (abstractC0626QtArr != null) {
                try {
                    if (abstractC0626QtArr.length > 0) {
                        InterfaceC0614Qg interfaceC0614QgA0J = this.A01.A0J(abstractC0626QtArr[0]);
                        if (this.A01.A0K().A04() && interfaceC0614QgA0J != null) {
                            String.format(Locale.US, A01(108, 21, 6), Integer.valueOf(interfaceC0614QgA0J.A7v()), interfaceC0614QgA0J.getUrl(), interfaceC0614QgA0J.A64());
                        }
                        if (interfaceC0614QgA0J != null) {
                            return interfaceC0614QgA0J;
                        }
                        throw new IllegalStateException(A01(87, 21, 119));
                    }
                } catch (Exception e) {
                    this.A02 = e;
                    if (this.A01.A0K().A04()) {
                        String.format(Locale.US, A01(64, 23, 98), e.getMessage());
                    }
                    cancel(true);
                    return null;
                }
            }
            throw new IllegalArgumentException(A01(0, 64, 69));
        } catch (Throwable th) {
            K0.A00(th, this);
            return null;
        }
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-18, 25, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, -2, 11, 29, 21, -54, 30, 11, 21, 15, 29, -54, 15, 34, 11, 13, 30, 22, 35, -54, 25, 24, 15, -54, 11, 28, 17, 31, 23, 15, 24, 30, -54, 25, 16, -54, 30, 35, 26, 15, -54, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, 15, 27, 27, 23, -25, 57, 44, 56, 60, 44, 58, 59, -25, 45, 40, 48, 51, 44, 43, 1, -25, -20, 58, 36, 80, 80, 76, -4, 78, 65, 79, 76, 75, 74, 79, 65, -4, 69, 79, -4, 74, 81, 72, 72, -67, -48, -34, -37, -38, -39, -34, -48, -91, -117, -112, -49, -117, -109, -112, -34, -108, -91, 117, -112, -34};
    }

    public AsyncTaskC0392Hf(HR hr, Qi qi, Executor executor) {
        this.A01 = hr;
        this.A00 = qi;
        this.A03 = executor;
    }

    private final void A03(InterfaceC0614Qg result) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.AAu(result);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }

    public final void A04(AbstractC0626Qt abstractC0626Qt) {
        super.executeOnExecutor(this.A03, abstractC0626Qt);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ InterfaceC0614Qg doInBackground(AbstractC0626Qt[] abstractC0626QtArr) throws Throwable {
        if (K0.A02(this)) {
            return null;
        }
        try {
            return A00(abstractC0626QtArr);
        } catch (Throwable th) {
            K0.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.ABI(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(InterfaceC0614Qg interfaceC0614Qg) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            A03(interfaceC0614Qg);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
