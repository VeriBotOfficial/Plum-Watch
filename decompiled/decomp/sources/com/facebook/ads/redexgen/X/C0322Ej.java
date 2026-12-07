package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0322Ej {
    public static String[] A04 = {"XHo", "ubtbrXFiKU0aMD9WZdFFXMvL5SNCKhBD", "k9cdhOGQS1oEdCdR21VeueSE4nGT", "BZNadIlHUT8LbNbZ8qdMYncW4fXCJJFh", "22DNreJXUwzG5I9t9ymbmjKefjfUTWMr", "OkM0GcBH5aVjMNZagw1JqhxPR8ijdnHI", "ik3Hzc9el9B7KCBCFVHKN4tCPL2D2JGF", "0FgMGgJ2UsG2ZcXwt2m5OtQLezKmVI44"};
    public final int A00;
    public final EW A01;
    public final long A02;
    public final CopyOnWriteArrayList<Ei> A03;

    public C0322Ej() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C0322Ej(CopyOnWriteArrayList<Ei> copyOnWriteArrayList, int r2, EW ew, long j) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = r2;
        this.A01 = ew;
        this.A02 = j;
    }

    private long A00(long j) {
        long jA01 = C9E.A01(j);
        if (jA01 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long mediaTimeMs = this.A02;
        return mediaTimeMs + jA01;
    }

    private void A01(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public final C0322Ej A02(int r7, EW ew, long j) {
        return new C0322Ej(this.A03, r7, ew, j);
    }

    public final void A03() {
        HI.A04(this.A01 != null);
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new EZ(this, listener));
        }
    }

    public final void A04() {
        HI.A04(this.A01 != null);
        String[] strArr = A04;
        if (strArr[4].charAt(4) != strArr[1].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[4] = "rYA4ryMG3XFm73cnSWA4HWNW3HUxv7KC";
        strArr2[1] = "1YJ2rSWw51hvYcz1kikUBhJeKIWd76IZ";
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new RunnableC0314Ea(this, listener));
        }
    }

    public final void A05() {
        HI.A04(this.A01 != null);
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new RunnableC0319Ef(this, listener));
        }
    }

    public final void A06(int r13, Format format, int r15, Object obj, long j) {
        A0C(new C0324El(1, r13, format, r15, obj, A00(j), -9223372036854775807L));
    }

    public final void A07(Handler handler, InterfaceC0325Em interfaceC0325Em) {
        HI.A03((handler == null || interfaceC0325Em == null) ? false : true);
        this.A03.add(new Ei(handler, interfaceC0325Em));
    }

    public final void A08(C0323Ek c0323Ek, C0324El c0324El) {
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new RunnableC0317Ed(this, listener, c0323Ek, c0324El));
        }
    }

    public final void A09(C0323Ek c0323Ek, C0324El c0324El) {
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new RunnableC0316Ec(this, listener, c0323Ek, c0324El));
        }
    }

    public final void A0A(C0323Ek c0323Ek, C0324El c0324El) {
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new RunnableC0315Eb(this, listener, c0323Ek, c0324El));
        }
    }

    public final void A0B(C0323Ek c0323Ek, C0324El c0324El, IOException iOException, boolean z) {
        for (Ei ei : this.A03) {
            A01(ei.A00, new RunnableC0318Ee(this, ei.A01, c0323Ek, c0324El, iOException, z));
        }
    }

    public final void A0C(C0324El c0324El) {
        for (Ei ei : this.A03) {
            InterfaceC0325Em listener = ei.A01;
            A01(ei.A00, new RunnableC0321Eh(this, listener, c0324El));
        }
    }

    public final void A0D(InterfaceC0325Em interfaceC0325Em) {
        for (Ei listenerAndHandler : this.A03) {
            if (listenerAndHandler.A01 == interfaceC0325Em) {
                this.A03.remove(listenerAndHandler);
            }
        }
    }

    public final void A0E(C0370Gg c0370Gg, int r23, int r24, Format format, int r26, Object obj, long j, long j2, long j3) {
        A0A(new C0323Ek(c0370Gg, j3, 0L, 0L), new C0324El(r23, r24, format, r26, obj, A00(j), A00(j2)));
    }

    public final void A0F(C0370Gg c0370Gg, int r23, int r24, Format format, int r26, Object obj, long j, long j2, long j3, long j4, long j5) {
        A08(new C0323Ek(c0370Gg, j3, j4, j5), new C0324El(r23, r24, format, r26, obj, A00(j), A00(j2)));
    }

    public final void A0G(C0370Gg c0370Gg, int r23, int r24, Format format, int r26, Object obj, long j, long j2, long j3, long j4, long j5) {
        A09(new C0323Ek(c0370Gg, j3, j4, j5), new C0324El(r23, r24, format, r26, obj, A00(j), A00(j2)));
    }

    public final void A0H(C0370Gg c0370Gg, int r23, int r24, Format format, int r26, Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
        A0B(new C0323Ek(c0370Gg, j3, j4, j5), new C0324El(r23, r24, format, r26, obj, A00(j), A00(j2)), iOException, z);
    }
}
