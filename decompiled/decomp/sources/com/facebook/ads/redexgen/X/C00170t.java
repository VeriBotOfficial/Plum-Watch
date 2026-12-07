package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00170t {
    public static InterfaceC00120o A00;

    public final InterfaceC00120o A00(YA ya, AdPlacementType adPlacementType) {
        InterfaceC00120o interfaceC00120o = A00;
        if (interfaceC00120o != null) {
            return interfaceC00120o;
        }
        switch (C00160s.A00[adPlacementType.ordinal()]) {
            case 1:
                return new C0899ak();
            case 2:
                return new C0898aj();
            case 3:
                return new C0896ah(ya);
            case 4:
                return new FD(ya);
            case 5:
                return new FA();
            default:
                return null;
        }
    }
}
