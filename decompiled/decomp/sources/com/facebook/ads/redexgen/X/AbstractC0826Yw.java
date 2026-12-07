package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0826Yw extends AbstractC01024f {
    public static byte[] A03;
    public static String[] A04 = {"WP5CpU5dCfM1vj2iCgRczyLeS833jqA7", "f0t6mABNpir4NiI1IJBR", "VMSqLwjWc3fXvu7D9B7JwatTJSWiKmSt", "2kGOlvpEajHcc9JJ5BV7kSrV8Uhb9VDh", "BGGgbgkg4NpzKA2XjpG6Q8iHB2GG9zH0", "ziOTckvigWpUqNYWulExTvMWDfbzI1Sq", "WkLWBkQ13lLgYVln8HDaQ7gYbGPRUWfj", "hZJ2tRP2pGaevCKAXmW2Fr9GhnOGACBf"};
    public ED A00;
    public Scroller A01;
    public final AbstractC01044h A02 = new C0827Yx(this);

    public static String A06(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        byte[] bArr = {-35, 10, -68, 5, 10, 15, 16, -3, 10, -1, 1, -68, 11, 2, -68, -21, 10, -30, 8, 5, 10, 3, -24, 5, 15, 16, 1, 10, 1, 14, -68, -3, 8, 14, 1, -3, 0, 21, -68, 15, 1, 16, -54};
        if (A04[2].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A04;
        strArr[3] = "Gfsvb5V6ZkZ1EjPhJmDEOg0wCX37AMGK";
        strArr[5] = "BogmwpJuEiSgKohE6B9VLJKkNQC2pxlX";
        A03 = bArr;
    }

    public abstract int A0C(AbstractC00994c abstractC00994c, int r2, int r3);

    public abstract View A0D(AbstractC00994c abstractC00994c);

    public abstract int[] A0H(AbstractC00994c abstractC00994c, View view);

    static {
        A09();
    }

    private final ZB A05(AbstractC00994c abstractC00994c) {
        return A0E(abstractC00994c);
    }

    private void A07() {
        this.A00.A1l(this.A02);
        this.A00.setOnFlingListener(null);
    }

    private void A08() throws IllegalStateException {
        if (this.A00.getOnFlingListener() == null) {
            this.A00.A1k(this.A02);
            this.A00.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException(A06(0, 43, 103));
    }

    private boolean A0A(AbstractC00994c abstractC00994c, int r9, int r10) {
        ZB zbA05;
        if (!(abstractC00994c instanceof InterfaceC01094o) || (zbA05 = A05(abstractC00994c)) == null) {
            return false;
        }
        int r5 = A0C(abstractC00994c, r9, r10);
        String[] strArr = A04;
        if (strArr[0].charAt(25) == strArr[7].charAt(25)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[0] = "3QNQgzU1MIdfo8xP0zEWa1SfaSPVi8u7";
        strArr2[7] = "BhxrOivCOMjMD1hwED78TbVHZR3oyoMb";
        if (r5 == -1) {
            return false;
        }
        zbA05.A0A(r5);
        abstractC00994c.A1L(zbA05);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01024f
    public final boolean A0B(int r5, int r6) {
        AbstractC00994c layoutManager = this.A00.getLayoutManager();
        if (layoutManager == null || this.A00.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.A00.getMinFlingVelocity();
        return (Math.abs(r6) > minFlingVelocity || Math.abs(r5) > minFlingVelocity) && A0A(layoutManager, r5, r6);
    }

    @Deprecated
    public ZB A0E(AbstractC00994c abstractC00994c) {
        if (!(abstractC00994c instanceof InterfaceC01094o)) {
            return null;
        }
        return new EC(this, this.A00.getContext());
    }

    public final void A0F() {
        AbstractC00994c layoutManager;
        View viewA0D;
        ED ed = this.A00;
        if (ed == null || (layoutManager = ed.getLayoutManager()) == null || (viewA0D = A0D(layoutManager)) == null) {
            return;
        }
        int[] r4 = A0H(layoutManager, viewA0D);
        if (r4[0] != 0 || r4[1] != 0) {
            this.A00.A1f(r4[0], r4[1]);
        }
    }

    public final void A0G(ED ed) throws IllegalStateException {
        ED ed2 = this.A00;
        if (ed2 == ed) {
            return;
        }
        if (ed2 != null) {
            A07();
        }
        this.A00 = ed;
        if (ed != null) {
            A08();
            this.A01 = new Scroller(this.A00.getContext(), new DecelerateInterpolator());
            A0F();
        }
    }
}
