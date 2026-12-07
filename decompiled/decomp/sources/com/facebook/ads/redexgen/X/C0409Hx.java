package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0409Hx {
    public static byte[] A00;
    public static String[] A01 = {"JF8j3t1HwJT5EX7h2jp0j9eMtppSOce9", "bVB", "ltH01aD2TBhyeSmW2ET0a07tTk5QkmFr", "AMMPHbHSbjritPLyUoLBmXYgXqsBcTWc", "Cd17kVbH8oozZtTedkioqyMXzNiJv0jO", "AlRpG3C8qavF3k0fHF7MzZY1YCESWA0o", "tU2sByQXaXHMLRkvLgWzE699OjFwn00c", "PTr"};
    public static final int A02;
    public static final String A03;
    public static final String A04;
    public static final String A05;
    public static final String A06;
    public static final Pattern A07;
    public static final Pattern A08;
    public static final Pattern A09;
    public static final int[] A0A;

    public static String A0J(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0U() {
        A00 = new byte[]{-110, -102, -66, -37, -32, -25, -22, -83, -77, -32, -42, -28, -31, -37, -42, -110, 122, 125, -80, -106, -126, -101, -74, -126, -69, -123, -126, -114, -78, -48, -121, -46, 126, 60, 112, 120, 112, 120, 112, 120, 112, 120, 61, 112, 65, 60, 112, 120, 112, 120, 61, 112, 65, 60, 112, 120, 112, 120, 61, 111, 104, -120, 113, 60, 112, 120, 112, 120, 61, 78, 60, 112, 120, 112, 120, 61, 78, 60, 112, 120, 112, 120, 61, 60, 111, 112, 66, 64, 113, 60, 112, 120, 63, 61, 61, 83, 60, 111, 110, -114, 113, -112, 60, 60, 112, 63, -112, 112, 65, 61, 60, 112, 120, 83, 112, 120, 61, 78, 83, 60, 112, 120, 112, 120, 61, 61, 61, 83, 112, 103, 66, 54, 62, -114, -68, -17, -26, -57, -29, -40, -16, -36, -23, -61, -32, -39, -90, -87, -91, -81, -91, -85, -74, -75, -89, -114, -103, -82, 120, 125, 121, -113, -96, 120, 120, -85, -128, 125, -119, -83, 122, 121, -87, 121, -113, 120, 120, -85, -128, 125, -119, -83, 122, 121, -99, 121, -113, 120, 120, -85, -128, 125, -119, -83, 122, 121, -108, 121, -113, 120, -92, 120, 120, -85, -128, 125, -119, -83, 122, 121, -104, 121, -113, 120, 120, -85, -128, 125, -119, -83, 122, 121, -99, 121, -113, 120, 120, -85, -128, 125, -119, 126, -83, 122, 121, -93, 121, -113, 121, -113, 116, -45, -42, -39, -46};
    }

    static {
        int r6;
        A0U();
        if (Build.VERSION.SDK_INT == 25 && Build.VERSION.CODENAME.charAt(0) == 'O') {
            r6 = 26;
        } else {
            r6 = Build.VERSION.SDK_INT;
        }
        A02 = r6;
        String str = Build.DEVICE;
        A03 = str;
        String str2 = Build.MANUFACTURER;
        A05 = str2;
        String str3 = Build.MODEL;
        A06 = str3;
        StringBuilder sbAppend = new StringBuilder().append(str);
        String strA0J = A0J(130, 2, 19);
        A04 = sbAppend.append(strA0J).append(str3).append(strA0J).append(str2).append(strA0J).append(r6).toString();
        A08 = Pattern.compile(A0J(33, 95, 17));
        A09 = Pattern.compile(A0J(157, 84, 77));
        A07 = Pattern.compile(A0J(16, 17, 82));
        A0A = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
    }

    public static float A00(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    public static int A01(int r1) {
        switch (r1) {
            case 0:
                return 16777216;
            case 1:
                return 3538944;
            case 2:
                return 13107200;
            case 3:
                return 131072;
            case 4:
                return 131072;
            default:
                throw new IllegalStateException();
        }
    }

    public static int A02(int r0) {
        switch (r0) {
            case 8:
                return 3;
            case 16:
                return 2;
            case 24:
                return Integer.MIN_VALUE;
            case 32:
                return 1073741824;
            default:
                return 0;
        }
    }

    public static int A03(int r1) {
        switch (r1) {
            case 1:
            case 12:
            case 14:
                return 3;
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public static int A04(int r0, int r1) {
        return ((r0 + r1) - 1) / r1;
    }

    public static int A05(int r0, int r1) {
        switch (r0) {
            case Integer.MIN_VALUE:
                return r1 * 3;
            case 2:
                return r1 * 2;
            case 3:
                return r1;
            case 4:
            case 1073741824:
                return r1 * 4;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static int A06(int r0, int r1, int r2) {
        return Math.max(r1, Math.min(r0, r2));
    }

    public static int A07(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static int A08(String str) {
        int length = str.length();
        HI.A03(length <= 4);
        int r6 = 0;
        String[] strArr = A01;
        String str2 = strArr[0];
        String str3 = strArr[2];
        int r1 = str2.charAt(23);
        int length2 = str3.charAt(23);
        if (r1 == length2) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[5] = "RAd5UdX59OQjNDT3JxhhOApVs8jjNxSn";
        strArr2[6] = "KQUp7Xf1mOR3tMOGflwFtA5yHXTPdbTM";
        for (int r4 = 0; r4 < length; r4++) {
            int r7 = r6 << 8;
            char cCharAt = str.charAt(r4);
            String[] strArr3 = A01;
            String str4 = strArr3[7];
            String str5 = strArr3[1];
            int result = str4.length();
            int length3 = str5.length();
            if (result != length3) {
                throw new RuntimeException();
            }
            String[] strArr4 = A01;
            strArr4[4] = "RubBwm4biJuQNNR1z7eA1TQZZC1gzQpZ";
            strArr4[3] = "Oqa0pFNkPWKQn3TTOi550MgIWhVzCj9Y";
            r6 = r7 | cCharAt;
        }
        return r6;
    }

    public static int A09(byte[] bArr, int r5, int r6, int r7) {
        while (r5 < r6) {
            int[] r2 = A0A;
            int i = bArr[r5];
            r7 = (r7 << 8) ^ r2[((r7 >>> 24) ^ (i & 255)) & 255];
            r5++;
        }
        return r7;
    }

    public static int A0A(long[] jArr, long j, boolean z, boolean z2) {
        int r3 = Arrays.binarySearch(jArr, j);
        if (r3 < 0) {
            r3 ^= -1;
        } else {
            do {
                r3++;
                int index = jArr.length;
                if (r3 >= index) {
                    break;
                }
            } while (jArr[r3] == j);
            if (z) {
                r3--;
            }
        }
        if (!z2) {
            return r3;
        }
        int index2 = jArr.length;
        return Math.min(index2 - 1, r3);
    }

    public static int A0B(long[] jArr, long j, boolean z, boolean z2) {
        int r3 = Arrays.binarySearch(jArr, j);
        if (r3 < 0) {
            int index = r3 + 2;
            r3 = -index;
        } else {
            do {
                r3--;
                if (r3 < 0) {
                    break;
                }
            } while (jArr[r3] == j);
            if (z) {
                r3++;
            }
        }
        return z2 ? Math.max(0, r3) : r3;
    }

    public static long A0C(long j, float f) {
        if (f == 1.0f) {
            return j;
        }
        double d = j * ((double) f);
        String[] strArr = A01;
        if (strArr[5].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[5] = "1ZOMuTiEMhtbRIz5bKadqRaXKsoHHbRP";
        strArr2[6] = "QnTjrxDrjRZtyDORwGSzxuPKKeihXfTh";
        return Math.round(d);
    }

    public static long A0D(long j, float f) {
        if (f == 1.0f) {
            return j;
        }
        return Math.round(j / ((double) f));
    }

    public static long A0E(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    public static long A0F(long j, long j2, long j3) {
        if (j3 >= j2 && j3 % j2 == 0) {
            return j / (j3 / j2);
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long j4 = j * (j2 / j3);
            String[] strArr = A01;
            if (strArr[0].charAt(23) == strArr[2].charAt(23)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "59M0YOVKrDavuRzBNhchXtbiUTOLY6ct";
            strArr2[3] = "nv0qDcEpgEd8nCO6bp9kjANCF9utEQKg";
            return j4;
        }
        return (long) (j * (j2 / j3));
    }

    public static long A0G(long j, long j2, long j3) {
        long j4 = j + j2;
        if (((j ^ j4) & (j2 ^ j4)) < 0) {
            return j3;
        }
        return j4;
    }

    public static long A0H(long j, long j2, long j3) {
        long j4 = j - j2;
        if (((j ^ j2) & (j ^ j4)) < 0) {
            return j3;
        }
        return j4;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    public static long A0I(long j, C02299v c02299v, long j2, long j3) {
        if (C02299v.A04.equals(c02299v)) {
            return j;
        }
        long jA0H = A0H(j, c02299v.A01, Long.MIN_VALUE);
        long jA0G = A0G(j, c02299v.A00, Long.MAX_VALUE);
        boolean z = true;
        boolean firstSyncPositionValid = jA0H <= j2 && j2 <= jA0G;
        if (jA0H <= j3) {
            String[] strArr = A01;
            if (strArr[7].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "rOtRm6QuRPH8qi2SZzi47vWl29tMYhIG";
            strArr2[3] = "R6btjf1RMRc5keSJHvpqh3VTGKeww4Yd";
            if (j3 > jA0G) {
                z = false;
            }
        } else {
            z = false;
        }
        if (firstSyncPositionValid && z) {
            long maxPositionUs = j2 - j;
            long jAbs = Math.abs(maxPositionUs);
            long maxPositionUs2 = j3 - j;
            if (jAbs <= Math.abs(maxPositionUs2)) {
                return j2;
            }
            return j3;
        }
        if (firstSyncPositionValid) {
            return j2;
        }
        if (z) {
            return j3;
        }
        return jA0H;
    }

    public static String A0K(Context context, String str) {
        String strA0J;
        try {
            strA0J = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            strA0J = A0J(133, 1, 76);
        }
        StringBuilder sbAppend = new StringBuilder().append(str);
        String versionName = A0J(132, 1, 12);
        StringBuilder sbAppend2 = sbAppend.append(versionName).append(strA0J);
        String versionName2 = A0J(0, 16, 111);
        StringBuilder sbAppend3 = sbAppend2.append(versionName2);
        String versionName3 = Build.VERSION.RELEASE;
        StringBuilder sbAppend4 = sbAppend3.append(versionName3);
        String versionName4 = A0J(128, 2, 68);
        StringBuilder sbAppend5 = sbAppend4.append(versionName4);
        String versionName5 = A0J(134, 18, 116);
        return sbAppend5.append(versionName5).toString();
    }

    public static String A0L(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Locale(str).getISO3Language();
        } catch (MissingResourceException unused) {
            return A0M(str);
        }
    }

    public static String A0M(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.US);
    }

    public static String A0N(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(Locale.US);
    }

    public static String A0O(String str) {
        int length = str.length();
        int r7 = 0;
        for (int i = 0; i < length; i++) {
            int percentCharacterCount = str.charAt(i);
            if (percentCharacterCount == 37) {
                r7++;
            }
        }
        if (r7 == 0) {
            return str;
        }
        int length2 = r7 * 2;
        int startOfNotEscaped = length - length2;
        StringBuilder sb = new StringBuilder(startOfNotEscaped);
        Matcher matcher = A07.matcher(str);
        int expectedLength = 0;
        while (r7 > 0 && matcher.find()) {
            int length3 = Integer.parseInt(matcher.group(1), 16);
            char c = (char) length3;
            int length4 = matcher.start();
            sb.append((CharSequence) str, expectedLength, length4).append(c);
            expectedLength = matcher.end();
            r7--;
        }
        if (expectedLength < length) {
            sb.append((CharSequence) str, expectedLength, length);
        }
        int length5 = sb.length();
        if (length5 != startOfNotEscaped) {
            return null;
        }
        return sb.toString();
    }

    public static String A0P(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String A0Q(byte[] bArr) {
        return new String(bArr, Charset.forName(A0J(152, 5, 94)));
    }

    public static String A0R(byte[] bArr, int r4, int r5) {
        return new String(bArr, r4, r5, Charset.forName(A0J(152, 5, 94)));
    }

    public static String A0S(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int r3 = 0; r3 < objArr.length; r3++) {
            sb.append(objArr[r3].getClass().getSimpleName());
            if (r3 < objArr.length - 1) {
                sb.append(A0J(130, 2, 19));
            }
        }
        return sb.toString();
    }

    public static ExecutorService A0T(String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactoryC0408Hw(str));
    }

    public static void A0V(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    public static void A0W(InterfaceC0366Gc interfaceC0366Gc) {
        if (interfaceC0366Gc != null) {
            try {
                interfaceC0366Gc.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void A0X(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void A0Y(Throwable th) throws Throwable {
        A0Z(th);
    }

    public static <T extends Throwable> void A0Z(Throwable th) throws Throwable {
        throw th;
    }

    public static void A0a(long[] jArr, long j, long j2) {
        if (j2 >= j) {
            long j3 = j2 % j;
            String[] strArr = A01;
            if (strArr[7].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "aDtdh5JcBBaWJ0l36IU12unkzAom61WH";
            strArr2[3] = "TKBn8eeBX9HT0995eIbPxApcyozCTpSm";
            if (j3 == 0) {
                long j4 = j2 / j;
                for (int i = 0; i < jArr.length; i++) {
                    long divisionFactor = jArr[i];
                    jArr[i] = divisionFactor / j4;
                }
                return;
            }
        }
        if (j2 < j && j % j2 == 0) {
            long j5 = j / j2;
            for (int i2 = 0; i2 < jArr.length; i2++) {
                long multiplicationFactor = jArr[i2];
                jArr[i2] = multiplicationFactor * j5;
            }
            return;
        }
        double d = j / j2;
        int r6 = 0;
        while (true) {
            int length = jArr.length;
            String[] strArr3 = A01;
            if (strArr3[7].length() != strArr3[1].length()) {
                String[] strArr4 = A01;
                strArr4[5] = "z2P3U6eAjWkNd94QbMv3FZH2cw2CwROX";
                strArr4[6] = "fla9XWK4U9FolyznFRaDI9c5wGrhI32q";
                if (r6 >= length) {
                    return;
                }
            } else {
                String[] strArr5 = A01;
                strArr5[7] = "FjF";
                strArr5[1] = "mVF";
                if (r6 >= length) {
                    return;
                }
            }
            double multiplicationFactor2 = (long) (jArr[r6] * d);
            jArr[r6] = multiplicationFactor2;
            r6++;
        }
    }

    public static boolean A0b(int r1) {
        return r1 == Integer.MIN_VALUE || r1 == 1073741824;
    }

    public static boolean A0c(int r1) {
        return r1 == 3 || r1 == 2 || r1 == Integer.MIN_VALUE || r1 == 1073741824 || r1 == 4;
    }

    public static boolean A0d(int r1) {
        return r1 == 10 || r1 == 13;
    }

    public static boolean A0e(Uri uri) {
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme)) {
            String scheme2 = A0J(241, 4, 106);
            if (!scheme2.equals(scheme)) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0f(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean A0g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static byte[] A0h(String str) {
        byte[] bArr = new byte[str.length() / 2];
        for (int r4 = 0; r4 < bArr.length; r4++) {
            int r3 = r4 * 2;
            int i = Character.digit(str.charAt(r3), 16) << 4;
            bArr[r4] = (byte) (i + Character.digit(str.charAt(r3 + 1), 16));
        }
        return bArr;
    }

    public static byte[] A0i(String str) {
        return str.getBytes(Charset.forName(A0J(152, 5, 94)));
    }

    public static int[] A0j(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] r3 = new int[size];
        String[] strArr = A01;
        String str = strArr[5];
        String str2 = strArr[6];
        int r1 = str.charAt(4);
        int length = str2.charAt(4);
        if (r1 == length) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[4] = "qkJvasGIgi3zbdcmDWONWoV42QfeFSN8";
        strArr2[3] = "LbB8o9ruE6ZWqRf815tKqiwznPIX7mJm";
        for (int r2 = 0; r2 < size; r2++) {
            int length2 = list.get(r2).intValue();
            r3[r2] = length2;
        }
        return r3;
    }

    public static <T> T[] A0k(T[] tArr, int r2) {
        HI.A03(r2 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, r2);
    }

    public static String[] A0l(String str, String str2) {
        return str.split(str2, -1);
    }

    public static String[] A0m(String str, String str2) {
        return str.split(str2, 2);
    }
}
