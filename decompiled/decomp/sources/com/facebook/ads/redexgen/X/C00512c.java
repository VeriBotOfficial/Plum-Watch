package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00512c {
    public static C00512c A05;
    public static byte[] A06;
    public static final Object A07;
    public final Context A00;
    public final Handler A01;
    public final HashMap<BroadcastReceiver, ArrayList<C00502b>> A04 = new HashMap<>();
    public final HashMap<String, ArrayList<C00502b>> A03 = new HashMap<>();
    public final ArrayList<C00492a> A02 = new ArrayList<>();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{-116, -116, -78, -43, -40, -32, -47, -34, -116, -48, -43, -48, -116, -38, -37, -32, -116, -39, -51, -32, -49, -44, -90, -116, -111, -111, -73, -38, -35, -27, -42, -29, -111, -34, -46, -27, -44, -39, -42, -43, -110, -111, -111, -34, -46, -27, -44, -39, -82, -95, -23, -102, -23, -32, -102, -29, -24, -18, -33, -24, -18, -102, 126, -47, -63, -58, -61, -53, -61, 126, -88, -54, -37, -48, -42, -43, -121, -45, -48, -38, -37, -95, -121, 27, 62, 50, 48, 59, 17, 65, 62, 48, 51, 50, 48, 66, 67, 28, 48, 61, 48, 54, 52, 65, -51, -31, -12, -29, -24, -23, -18, -25, -96, -31, -25, -31, -23, -18, -13, -12, -96, -26, -23, -20, -12, -27, -14, -96, -80, -61, -47, -51, -54, -44, -57, -52, -59, 126, -46, -41, -50, -61, 126, -19, -17, 0, -11, -5, -6, -3, -5, 14, -1, 1, 9, 12, 19, 9, 6, 25, 6, 29, 34, 25, 14, -53, -60, -63, -60, -59, -51, -60, 118, -56, -69, -73, -55, -59, -60};
    }

    static {
        A03();
        A07 = new Object();
    }

    public C00512c(Context context) {
        this.A00 = context;
        final Looper mainLooper = context.getMainLooper();
        this.A01 = new Handler(mainLooper) { // from class: com.facebook.ads.redexgen.X.2Z
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        this.A00.A02();
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            }
        };
    }

    public static C00512c A00(Context context) {
        C00512c c00512c;
        synchronized (A07) {
            if (A05 == null) {
                A05 = new C00512c(context.getApplicationContext());
            }
            c00512c = A05;
        }
        return c00512c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C00492a[] c00492aArr;
        while (true) {
            synchronized (this.A04) {
                int size = this.A02.size();
                if (size > 0) {
                    c00492aArr = new C00492a[size];
                    this.A02.toArray(c00492aArr);
                    this.A02.clear();
                } else {
                    return;
                }
            }
            for (C00492a c00492a : c00492aArr) {
                int j = c00492a.A01.size();
                for (int nbr = 0; nbr < j; nbr++) {
                    C00502b c00502b = c00492a.A01.get(nbr);
                    if (!c00502b.A01) {
                        c00502b.A02.onReceive(this.A00, c00492a.A00);
                    }
                }
            }
        }
    }

    public final void A05(BroadcastReceiver broadcastReceiver) {
        synchronized (this.A04) {
            ArrayList<C00502b> arrayListRemove = this.A04.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                C00502b c00502b = arrayListRemove.get(size);
                c00502b.A01 = true;
                for (int j = 0; j < c00502b.A03.countActions(); j++) {
                    String action = c00502b.A03.getAction(j);
                    ArrayList<C00502b> arrayList = this.A03.get(action);
                    if (arrayList != null) {
                        int i = arrayList.size();
                        for (int i2 = i - 1; i2 >= 0; i2--) {
                            C00502b c00502b2 = arrayList.get(i2);
                            if (c00502b2.A02 == broadcastReceiver) {
                                c00502b2.A01 = true;
                                arrayList.remove(i2);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.A03.remove(action);
                        }
                    }
                }
            }
        }
    }

    public final void A06(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.A04) {
            C00502b c00502b = new C00502b(intentFilter, broadcastReceiver);
            ArrayList<C00502b> arrayList = this.A04.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.A04.put(broadcastReceiver, arrayList);
            }
            arrayList.add(c00502b);
            for (int r3 = 0; r3 < intentFilter.countActions(); r3++) {
                String action = intentFilter.getAction(r3);
                ArrayList<C00502b> arrayList2 = this.A03.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.A03.put(action, arrayList2);
                }
                arrayList2.add(c00502b);
            }
        }
    }

    public final boolean A07(Intent intent) {
        String str;
        String strA01;
        synchronized (this.A04) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.A00.getContentResolver());
            Uri data = intent.getData();
            String type = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                String str2 = A01(128, 15, 14) + strResolveTypeIfNeeded + A01(62, 8, 14) + type + A01(51, 11, 42) + intent;
            }
            ArrayList<C00502b> arrayList = this.A03.get(intent.getAction());
            if (arrayList != null) {
                if (z) {
                    String str3 = A01(70, 13, 23) + arrayList;
                }
                ArrayList arrayList2 = null;
                int r1 = 0;
                while (r1 < arrayList.size()) {
                    C00502b c00502b = arrayList.get(r1);
                    if (z) {
                        String str4 = A01(104, 24, 48) + c00502b.A03;
                    }
                    if (!c00502b.A00) {
                        str = strResolveTypeIfNeeded;
                        int r12 = c00502b.A03.match(action, strResolveTypeIfNeeded, type, data, categories, A01(83, 21, 127));
                        if (r12 >= 0) {
                            if (z) {
                                String str5 = A01(24, 27, 33) + Integer.toHexString(r12);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c00502b);
                            c00502b.A00 = true;
                        } else if (z) {
                            switch (r12) {
                                case -4:
                                    strA01 = A01(149, 8, 74);
                                    break;
                                case -3:
                                    strA01 = A01(143, 6, 60);
                                    break;
                                case -2:
                                    strA01 = A01(157, 4, 85);
                                    break;
                                case -1:
                                    strA01 = A01(161, 4, 89);
                                    break;
                                default:
                                    strA01 = A01(165, 14, 6);
                                    break;
                            }
                            String str6 = A01(0, 24, 28) + strA01;
                        }
                    } else if (z) {
                        str = strResolveTypeIfNeeded;
                    } else {
                        str = strResolveTypeIfNeeded;
                    }
                    r1++;
                    strResolveTypeIfNeeded = str;
                }
                if (arrayList2 != null) {
                    for (int r3 = 0; r3 < arrayList2.size(); r3++) {
                        ((C00502b) arrayList2.get(r3)).A00 = false;
                    }
                    this.A02.add(new C00492a(intent, arrayList2));
                    if (!this.A01.hasMessages(1)) {
                        this.A01.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
