package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0462Kc {
    public static byte[] A00;
    public static String[] A01 = {"7ohGC5g", "BESl4Xd", "iUgFvmR9fU9rB14tb7We98OmvwePZ1", "TAphUfcpA", "kzqdOSSqZA4kTMjsfdu0WHMTMSeOJpsG", "kkWiSP6EEdgokKFwFZk1KzEPUpP5pdBL", "Sq5ynKeXE6NTcDzdnBNMA", "lzNSrnHLqWOxwLQ"};

    public static String A05(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            byte b = (byte) ((bArrCopyOfRange[r7] - r6) - 114);
            if (A01[3].length() == 19) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "rgUP3FcFDVOOAnn";
            strArr[6] = "C5ye4JewP89EotTU6TfsV";
            bArrCopyOfRange[r7] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A00 = new byte[]{7, 58, 64, 12, 89, 32, 12, 57, 60, 58, 64, 12, 89, 32, 12, 57, 15, 12, 24, 10, 13, 12, 60, 9, 8, 30, 3, 20, 37, 38, 28, 33, 26, -45, 40, 37, 31, -45, -40, 38, -45, 22, 20, 40, 38, 24, 23, -45, 24, 43, 22, 24, 35, 39, 28, 34, 33, -19, -45, -40, 38, -31, -24, 48, 39, 60, 39, -26, 59, 56, 47, -26, -24, -21, 57, -24, -26, 52, 53, 58, -26, 43, 55, 59, 39, 50, -26, 58, 53, -26, 39, 52, 42, 56, 53, 47, 42, -26, 59, 56, 47, -26, -24, -21, 57, -24, -12, -26, 10, 43, 40, 59, 45, -26, 47, 52, 44, 53, 0, -26, -21, 57, -12, -26, 21, 56, 47, 45, 47, 52, 39, 50, -26, 59, 56, 47, 0, -26, -21, 57, -9, -18, 3, -18, -30, -1, -10, -83, -18, 2, 1, -11, -4, -1, -10, 1, 6, -57, -83, -81, -78, 0, -81, -69, -83, -18, -5, -15, -1, -4, -10, -15, -30, -1, -10, -83, -18, 2, 1, -11, -4, -1, -10, 1, 6, -57, -83, -81, -78, 0, -81, -69, 22, 13, 34, 13, 1, 30, 21, -52, 27, 28, 13, 29, 33, 17, -52, 28, 13, 30, 32, -26, -52, -50, -47, 31, -50, -38, -52, 13, 26, 16, 30, 27, 21, 16, 1, 30, 21, -52, 27, 28, 13, 29, 33, 17, -52, 28, 13, 30, 32, -26, -52, -50, -47, 31, -50, -38, 48, 39, 60, 39, 27, 56, 47, -26, 54, 39, 58, 46, 0, -26, -24, -21, 57, -24, -12, -26, 39, 52, 42, 56, 53, 47, 42, 27, 56, 47, -26, 54, 39, 58, 46, 0, -26, -24, -21, 57, -24, -12, 1, -8, 13, -8, -20, 9, 0, -73, 10, -6, -1, -4, 4, -4, -47, -73, -71, -68, 10, -71, -59, -73, -8, 5, -5, 9, 6, 0, -5, -20, 9, 0, -73, 10, -6, -1, -4, 4, -4, -47, -73, -71, -68, 10, -71, -59};
    }

    static {
        A09();
    }

    public static Uri A00(String str) {
        Uri uri = Uri.parse(str);
        Y9 y9A00 = C7R.A00();
        if (y9A00 != null) {
            boolean zA2K = IP.A2K(y9A00);
            if (A01[4].charAt(6) != 'S') {
                throw new RuntimeException();
            }
            A01[4] = "EnCbrOSPna2eJt3ahTIDz2YGURRqGvvY";
            if (!zA2K) {
                return uri;
            }
        }
        if (!A0D(uri)) {
            Uri androidUri = A01(str);
            return androidUri;
        }
        A0A(str, uri);
        if (A01[0].length() == 17) {
            throw new RuntimeException();
        }
        A01[0] = "gq60LFwB18XMq";
        return uri;
    }

    public static Uri A01(String str) {
        try {
            URI r2 = new URI(str);
            if (r2.isOpaque()) {
                Uri androidUri = A03(r2);
                A0B(str, r2, androidUri);
                return androidUri;
            }
            Uri androidUri2 = A02(r2);
            A0C(str, r2, androidUri2, false);
            return androidUri2;
        } catch (URISyntaxException e) {
            throw A04(str, e);
        }
    }

    public static Uri A02(URI r2) {
        return new Uri.Builder().scheme(r2.getScheme()).encodedAuthority(r2.getRawAuthority()).encodedPath(r2.getRawPath()).encodedQuery(r2.getRawQuery()).encodedFragment(r2.getRawFragment()).build();
    }

    public static Uri A03(URI r2) {
        return new Uri.Builder().scheme(r2.getScheme()).encodedOpaquePart(r2.getRawSchemeSpecificPart()).encodedFragment(r2.getRawFragment()).build();
    }

    public static SecurityException A04(String str, URISyntaxException uRISyntaxException) {
        return new SecurityException(String.format(Locale.US, A05(26, 36, 65), str, uRISyntaxException.getMessage()));
    }

    public static URI A06(Uri uri) {
        try {
            URI r1 = new URI(uri.toString());
            if (A0F(r1, uri)) {
                return r1;
            }
            return null;
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    public static URI A07(String str, Uri uri) {
        try {
            return new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), uri.getPath(), uri.getQuery(), uri.getFragment());
        } catch (URISyntaxException e) {
            if (A01[3].length() == 19) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "2Q8u2ghBzy6EIpF";
            strArr[6] = "vCUILh5Fo1xS1klaxOFGD";
            URI r0 = A06(uri);
            if (r0 != null) {
                return r0;
            }
            throw A04(str, e);
        }
    }

    public static URI A08(String str, Uri uri) {
        try {
            return new URI(uri.getScheme(), uri.getSchemeSpecificPart(), uri.getFragment());
        } catch (URISyntaxException e) {
            throw A04(str, e);
        }
    }

    public static void A0A(String str, Uri uri) throws SecurityException {
        if (uri.isOpaque()) {
            URI javaUri = A08(str, uri);
            A0B(str, javaUri, uri);
        } else {
            URI r1 = A07(str, uri);
            A0C(str, r1, uri, A0F(r1, uri));
        }
    }

    public static void A0B(String str, URI r11, Uri uri) {
        boolean zA0E = A0E(r11.getScheme(), uri.getScheme());
        boolean zA0E2 = A0E(r11.getSchemeSpecificPart(), uri.getSchemeSpecificPart());
        if (zA0E && zA0E2) {
            return;
        }
        String strA05 = A05(0, 0, 114);
        if (!zA0E) {
            strA05 = strA05 + String.format(Locale.US, A05(290, 46, 37), r11.getScheme(), uri.getScheme());
        }
        if (!zA0E2) {
            strA05 = strA05 + String.format(Locale.US, A05(192, 56, 58), r11.getSchemeSpecificPart(), uri.getSchemeSpecificPart());
        }
        throw new SecurityException(String.format(Locale.US, A05(63, 77, 84), r11.toString(), uri.toString(), strA05, str));
    }

    public static void A0C(String str, URI r13, Uri uri, boolean z) {
        boolean zA0E = A0E(r13.getScheme(), uri.getScheme());
        boolean zA0E2 = A0E(r13.getAuthority(), uri.getAuthority());
        boolean zA0E3 = A0E(r13.getPath(), uri.getPath());
        String strA05 = A05(0, 0, 114);
        if (!zA0E) {
            strA05 = strA05 + String.format(Locale.US, A05(290, 46, 37), r13.getScheme(), uri.getScheme());
        }
        if (!z && !zA0E2) {
            strA05 = strA05 + String.format(Locale.US, A05(140, 52, 27), r13.getAuthority(), uri.getAuthority());
        }
        if (!zA0E3) {
            strA05 = strA05 + String.format(Locale.US, A05(248, 42, 84), r13.getPath(), uri.getPath());
        }
        if (zA0E && zA0E2 && zA0E3) {
        } else {
            throw new SecurityException(String.format(Locale.US, A05(63, 77, 84), r13.toString(), uri.toString(), strA05, str));
        }
    }

    public static boolean A0D(Uri uri) {
        if (uri.getScheme() == null) {
            return true;
        }
        return uri.getScheme().matches(A05(0, 26, 109));
    }

    public static boolean A0E(String str, String str2) {
        String strA05 = A05(0, 0, 114);
        if (str == null || str.equals(strA05)) {
            return str2 == null || str2.equals(strA05);
        }
        return str.equals(str2);
    }

    public static boolean A0F(URI r2, Uri uri) {
        String host = uri.getHost();
        String androidHost = r2.getHost();
        if (androidHost == null && host != null) {
            String androidHost2 = A05(62, 1, 23);
            if (host.contains(androidHost2)) {
                return true;
            }
        }
        return false;
    }
}
