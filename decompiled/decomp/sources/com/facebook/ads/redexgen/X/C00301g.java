package com.facebook.ads.redexgen.X;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C00301g extends C3P {
    @Override // com.facebook.ads.redexgen.X.C00753c
    public Object A00(int r2, int r3, int r4, int r5, boolean z, boolean z2) {
        return AccessibilityNodeInfo.CollectionItemInfo.obtain(r2, r3, r4, r5, z);
    }

    @Override // com.facebook.ads.redexgen.X.C00753c
    public Object A01(int r2, int r3, boolean z, int r5) {
        return AccessibilityNodeInfo.CollectionInfo.obtain(r2, r3, z);
    }

    @Override // com.facebook.ads.redexgen.X.C00753c
    public final void A03(AccessibilityNodeInfo accessibilityNodeInfo, Object obj) {
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) obj);
    }

    @Override // com.facebook.ads.redexgen.X.C00753c
    public final void A04(AccessibilityNodeInfo accessibilityNodeInfo, Object obj) {
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) obj);
    }
}
