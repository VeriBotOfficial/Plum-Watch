package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0835Zf implements LE<Bundle> {
    public static byte[] A03;
    public final C2F A00;
    public final InterfaceC0590Ph A01;
    public final List<C0834Ze> A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{126, 121, 108, 121, 100, 126, 121, 100, 110, 126, 106, 123, 109, 106, 109};
    }

    public C0835Zf(List<C2D> list, Bundle bundle, InterfaceC0590Ph interfaceC0590Ph) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC0590Ph;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(A00(10, 5, 15));
        for (int r4 = 0; r4 < list.size(); r4++) {
            this.A02.add(new C0834Ze(list.get(r4), (Bundle) parcelableArrayList.get(r4)));
        }
        this.A00 = (C2F) L8.A00(bundle.getByteArray(A00(0, 10, 28)));
    }

    public C0835Zf(List<C2D> list, InterfaceC0590Ph interfaceC0590Ph) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC0590Ph;
        Iterator<C2D> it = list.iterator();
        while (it.hasNext()) {
            this.A02.add(new C0834Ze(it.next()));
        }
        this.A00 = new C2F();
    }

    public final Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(0, 10, 28), L8.A01(this.A00));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.A02.size());
        Iterator<C0834Ze> it = this.A02.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = it.next().A05();
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(A00(10, 5, 15), arrayList);
        return bundle;
    }

    public final C2F A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<C0834Ze> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A06();
        }
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double d, double d2) {
        if (d2 >= 0.0d) {
            this.A00.A05(d, d2);
        }
        double dA8B = this.A01.A8B();
        this.A00.A04(d, dA8B);
        Iterator<C0834Ze> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A07(d, dA8B);
        }
    }
}
