package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00833l {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3j] */
    public static C00813j A00(final InterfaceC00823k interfaceC00823k) {
        return new AccessibilityNodeProvider() { // from class: com.facebook.ads.redexgen.X.3j
            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final AccessibilityNodeInfo createAccessibilityNodeInfo(int r2) {
                return (AccessibilityNodeInfo) interfaceC00823k.A4T(r2);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int r3) {
                return interfaceC00823k.A5c(str, r3);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final boolean performAction(int r2, int r3, Bundle bundle) {
                return interfaceC00823k.ADn(r2, r3, bundle);
            }
        };
    }
}
