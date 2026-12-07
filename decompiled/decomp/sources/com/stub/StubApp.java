package com.stub;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.os.Build;
import android.util.TypedValue;
import com.qihoo.util.DtcLoader;
import com.qihoo.util.a;
import dalvik.system.DexFile;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class StubApp extends Application {
    private static Context d;
    private static Application a = null;
    public static String strEntryApplication = "entryRunApplication";
    private static Application b = null;
    private static String c = "libjiagu";
    private static boolean loadFromLib = false;
    private static boolean needX86Bridge = false;
    private static boolean returnIntern = true;
    private static String e = null;
    private static String f = null;
    private static String g = null;
    private static String h = null;
    private static String i = null;
    private static Map<Integer, String> j = new ConcurrentHashMap();
    private static Map<String, Set<String>> perm = new ConcurrentHashMap();

    public static native void fcmark();

    public static native void interface11(int r0);

    public static native Enumeration<String> interface12(DexFile dexFile);

    public static native long interface13(int r0, long j2, long j3, long j4, int r7, int r8, long j5);

    public static native String interface14(int r0);

    public static native AssetFileDescriptor interface17(AssetManager assetManager, String str);

    public static native InputStream interface18(Class cls, String str);

    public static native InputStream interface19(ClassLoader classLoader, String str);

    public static native void interface20();

    public static native void interface21(Application application);

    public static native void interface22(int r0, String[] strArr, int[] r2);

    public static native void interface24(Activity activity, String[] strArr, int r2);

    public static native ZipEntry interface30(ZipFile zipFile, String str);

    public static native void interface5(Application application);

    public static native InputStream interface51(Resources resources, int r1);

    public static native InputStream interface52(Resources resources, int r1, TypedValue typedValue);

    public static native AssetFileDescriptor interface53(Resources resources, int r1);

    public static native MediaPlayer interface54(Context context, int r1);

    public static native MediaPlayer interface55(Context context, int r1, AudioAttributes audioAttributes, int r3);

    public static native int interface56(SoundPool soundPool, Context context, int r2, int r3);

    public static native String interface6(String str);

    public static native boolean interface7(Application application, Context context);

    public static native boolean interface8(Application application, Context context);

    public static native Location mark(LocationManager locationManager, String str);

    public static native void mark();

    public static native void mark(Location location);

    public static native synchronized Object n010333(Object obj, Object obj2);

    public static native void n0110();

    public static native boolean n0111();

    public static native void n01110(int r0);

    public static native boolean n01111(int r0);

    public static native void n011110(int r0, int r1);

    public static native boolean n011111(boolean z, int r1);

    public static native void n01111110(float f2, float f3, float f4, float f5);

    public static native float n01111111(float f2, float f3, float f4, float f5);

    public static native void n0111111110(int r0, float f2, float f3, float f4, float f5, int r5);

    public static native void n011111111111111111111110(float f2, float f3, float f4, int r3, int r4, float f5, float f6, float f7, float f8, int r9, float f9, float f10, float f11, float f12, float f13, float f14, int r16, float f15, float f16, float f17);

    public static native void n0111111111111111111111111111111111111111111111111113111110(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, int r9, int r10, int r11, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, int r21, float f20, float f21, float f22, float f23, float f24, float f25, float f26, float f27, float f28, int r31, int r32, int r33, float f29, int r35, int r36, int r37, int r38, int r39, float f30, int r41, int r42, int r43, int r44, int r45, int r46, float f31, Object obj, int r49, int r50, int r51, int r52, int r53);

    public static native Object n0111111113(float f2, float f3, float f4, float f5, float f6, float f7);

    public static native long n01111112(float f2, float f3, float f4, int r3);

    public static native void n011111120(float f2, float f3, float f4, float f5, long j2);

    public static native Object n011111123(int r0, float f2, float f3, float f4, long j2);

    public static native void n011111220(float f2, float f3, float f4, long j2, long j3);

    public static native int n01111122221221121(int r0, boolean z, int r2, long j2, long j3, double d2, long j4, float f2, double d3, double d4, int r16, int r17, double d5);

    public static native void n0111120(float f2, float f3, long j2);

    public static native boolean n0111131(float f2, float f3, Object obj);

    public static native void n01111320(int r0, int r1, Object obj, long j2);

    public static native boolean n01111331(float f2, float f3, Object obj, Object obj2);

    public static native Object n01111333(int r0, int r1, Object obj, Object obj2);

    public static native long n01112(int r0);

    public static native void n011120(int r0, long j2);

    public static native void n0111210(int r0, long j2, boolean z);

    public static native boolean n0111211(int r0, long j2, int r3);

    public static native void n01112110(int r0, long j2, float f2, float f3);

    public static native void n011121110(int r0, long j2, boolean z, int r4, int r5);

    public static native void n01112111110(int r0, long j2, int r3, int r4, int r5, int r6, int r7);

    public static native void n011121111110(int r0, long j2, int r3, int r4, int r5, int r6, int r7, int r8);

    public static native Object n0111211113(int r0, long j2, int r3, int r4, int r5, int r6);

    public static native boolean n0111211113111(int r0, long j2, int r3, int r4, float f2, float f3, Object obj, boolean z, boolean z2);

    public static native Object n01112113(int r0, long j2, int r3, int r4);

    public static native long n0111212(int r0, long j2, int r3);

    public static native Object n0111213(int r0, long j2, boolean z);

    public static native long n011122(int r0, long j2);

    public static native void n0111220(int r0, long j2, long j3);

    public static native double n0111222(float f2, double d2, double d3);

    public static native void n011122220(int r0, double d2, double d3, double d4, long j2);

    public static native void n0111230(int r0, long j2, Object obj);

    public static native boolean n0111231(int r0, long j2, Object obj);

    public static native void n01112310(int r0, long j2, Object obj, int r4);

    public static native void n011123130(int r0, long j2, Object obj, int r4, Object obj2);

    public static native void n0111232111110(int r0, long j2, Object obj, long j3, int r6, int r7, int r8, int r9, int r10);

    public static native Object n0111233(int r0, long j2, Object obj);

    public static native void n01112330(int r0, long j2, Object obj, Object obj2);

    public static native long n01112332(int r0, long j2, Object obj, Object obj2);

    public static native void n01112333111111110(int r0, long j2, Object obj, Object obj2, Object obj3, int r6, int r7, int r8, float f2, boolean z, int r11, int r12, int r13);

    public static native Object n01113(int r0);

    public static native int n011131(int r0, Object obj);

    public static native void n0111310(int r0, Object obj, int r2);

    public static native boolean n0111311(int r0, Object obj, int r2);

    public static native void n011131220(int r0, Object obj, int r2, long j2, long j3);

    public static native long n011132(int r0, Object obj);

    public static native void n0111330(int r0, Object obj, Object obj2);

    public static native int n0111331(int r0, Object obj, Object obj2);

    public static native Object n0111333(int r0, Object obj, Object obj2);

    public static native int n011133311(int r0, Object obj, Object obj2, Object obj3, int r4);

    public static native long n0112();

    public static native void n01120(long j2);

    public static native int n01121(long j2);

    public static native void n011210(long j2, int r2);

    public static native int n011211(long j2, int r2);

    public static native void n0112110(long j2, int r2, int r3);

    public static native boolean n0112111(long j2, int r2, int r3);

    public static native void n01121110(long j2, int r2, int r3, int r4);

    public static native float n01121111(long j2, int r2, int r3, float f2);

    public static native boolean n011211111(long j2, float f2, float f3, float f4, float f5);

    public static native float n0112111111(long j2, int r2, int r3, int r4, int r5, int r6);

    public static native void n0112111111111110(long j2, int r2, int r3, int r4, int r5, int r6, int r7, int r8, float f2, float f3, float f4, int r12);

    public static native int n01121111122221(long j2, int r2, int r3, int r4, int r5, int r6, double d2, double d3, double d4, double d5);

    public static native Object n011211113(long j2, int r2, int r3, int r4, int r5);

    public static native Object n01121113(long j2, boolean z, int r3, int r4);

    public static native void n011211130(long j2, int r2, int r3, int r4, Object obj);

    public static native int n011211131(long j2, int r2, int r3, int r4, Object obj);

    public static native void n01121130(long j2, float f2, float f3, Object obj);

    public static native boolean n01121131(long j2, int r2, int r3, Object obj);

    public static native void n011211310(long j2, int r2, int r3, Object obj, int r5);

    public static native int n011211331(long j2, int r2, int r3, Object obj, Object obj2);

    public static native boolean n0112113331(long j2, int r2, int r3, Object obj, Object obj2, Object obj3);

    public static native boolean n0112121(long j2, int r2, long j3);

    public static native boolean n01121211(long j2, int r2, long j3, int r5);

    public static native int n01121211111131(long j2, int r2, long j3, int r5, int r6, int r7, boolean z, int r9, boolean z2, Object obj);

    public static native Object n011213(long j2, int r2);

    public static native void n0112130(long j2, int r2, Object obj);

    public static native int n0112131(long j2, int r2, Object obj);

    public static native boolean n01121311(long j2, int r2, Object obj, int r4);

    public static native void n0112131330(long j2, int r2, Object obj, int r4, Object obj2, Object obj3);

    public static native boolean n011213211(long j2, int r2, Object obj, long j3, int r6);

    public static native long n01122(long j2);

    public static native void n011220(long j2, long j3);

    public static native int n011221(long j2, long j3);

    public static native void n0112210(long j2, long j3, int r4);

    public static native boolean n0112211(long j2, long j3, int r4);

    public static native void n011221112120(double d2, double d3, float f2, float f3, float f4, double d4, int r9, long j2);

    public static native Object n01122113(double d2, double d3, int r4, int r5);

    public static native void n0112220(long j2, double d2, double d3);

    public static native boolean n0112221(long j2, long j3, long j4);

    public static native void n01122210(long j2, long j3, long j4, int r6);

    public static native void n0112221111110(double d2, double d3, double d4, float f2, float f3, float f4, int r9, int r10, int r11);

    public static native void n01122220(long j2, double d2, double d3, double d4);

    public static native boolean n01122221(long j2, double d2, double d3, double d4);

    public static native void n01122221220(double d2, double d3, double d4, double d5, int r8, long j2, double d6);

    public static native void n011222213120(double d2, double d3, double d4, double d5, int r8, Object obj, int r10, long j2);

    public static native double n01122222(double d2, double d3, double d4, double d5);

    public static native boolean n011222221(long j2, double d2, double d3, double d4, double d5);

    public static native Object n01122222123(double d2, double d3, double d4, double d5, double d6, int r10, long j2);

    public static native void n0112222220(double d2, double d3, double d4, double d5, double d6, long j2);

    public static native void n011222222210(double d2, double d3, double d4, double d5, double d6, double d7, long j2, int r14);

    public static native void n0112222222110(double d2, double d3, double d4, double d5, double d6, double d7, long j2, int r14, int r15);

    public static native void n01122222222112211221210(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, float f2, int r17, double d10, long j2, int r22, int r23, double d11, double d12, int r28, long j3, int r31);

    public static native void n01122222222120(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int r16, long j2);

    public static native void n0112222222220(double d2, double d3, double d4, double d5, double d6, double d7, long j2, double d8, double d9);

    public static native Object n01122223(double d2, double d3, double d4, long j2);

    public static native Object n0112222332133(double d2, double d3, double d4, double d5, Object obj, Object obj2, long j2, int r12, Object obj3);

    public static native void n01122230(double d2, double d3, long j2, Object obj);

    public static native void n0112223120(double d2, double d3, double d4, Object obj, int r7, long j2);

    public static native void n011222320(double d2, double d3, double d4, Object obj, long j2);

    public static native void n0112223320(double d2, double d3, double d4, Object obj, Object obj2, long j2);

    public static native Object n011223(double d2, double d3);

    public static native void n0112231210(double d2, double d3, Object obj, int r5, long j2, int r8);

    public static native void n01122320(double d2, double d3, Object obj, long j2);

    public static native Object n01122323(double d2, double d3, Object obj, long j2);

    public static native void n01122330(double d2, double d3, Object obj, Object obj2);

    public static native Object n01123(long j2);

    public static native void n011230(long j2, Object obj);

    public static native int n011231(long j2, Object obj);

    public static native void n0112310(long j2, Object obj, boolean z);

    public static native boolean n0112311(long j2, Object obj, int r3);

    public static native void n01123110(long j2, Object obj, int r3, int r4);

    public static native boolean n01123111(long j2, Object obj, int r3, int r4);

    public static native boolean n011231111(long j2, Object obj, int r3, int r4, boolean z);

    public static native int n01123131(long j2, Object obj, int r3, Object obj2);

    public static native boolean n0112313111(long j2, Object obj, int r3, Object obj2, int r5, int r6);

    public static native long n011232(long j2, Object obj);

    public static native void n0112320(long j2, Object obj, double d2);

    public static native Object n0112323(long j2, Object obj, long j3);

    public static native Object n011233(long j2, Object obj);

    public static native void n0112330(long j2, Object obj, Object obj2);

    public static native int n0112331(long j2, Object obj, Object obj2);

    public static native Object n0112333(long j2, Object obj, Object obj2);

    public static native Object n0113();

    public static native void n01130(Object obj);

    public static native boolean n01131(Object obj);

    public static native void n011310(Object obj, int r1);

    public static native int n011311(Object obj, boolean z);

    public static native int n0113111(Object obj, int r1, int r2);

    public static native int n01131111111321(Object obj, int r1, int r2, int r3, int r4, int r5, int r6, boolean z, Object obj2, long j2);

    public static native Object n01131111123(Object obj, int r1, int r2, int r3, int r4, float f2, double d2);

    public static native Object n01131111133(Object obj, int r1, int r2, int r3, int r4, int r5, Object obj2);

    public static native Object n011311113(Object obj, int r1, int r2, int r3, boolean z);

    public static native int n0113111131(Object obj, int r1, int r2, int r3, boolean z, Object obj2);

    public static native void n01131111310(Object obj, int r1, int r2, int r3, int r4, Object obj2, int r6);

    public static native int n011311113321(Object obj, int r1, int r2, int r3, boolean z, Object obj2, Object obj3, long j2);

    public static native Object n01131113(Object obj, int r1, int r2, int r3);

    public static native int n011311131(Object obj, int r1, int r2, int r3, Object obj2);

    public static native Object n0113113(Object obj, int r1, int r2);

    public static native void n01131130(Object obj, int r1, int r2, Object obj2);

    public static native long n01131132(Object obj, int r1, int r2, Object obj2);

    public static native int n01131211(Object obj, int r1, long j2, int r4);

    public static native Object n011313(Object obj, int r1);

    public static native void n0113130(Object obj, int r1, Object obj2);

    public static native int n01131311(Object obj, int r1, Object obj2, boolean z);

    public static native void n0113131310(Object obj, int r1, Object obj2, int r3, Object obj3, int r5);

    public static native void n01131320(Object obj, int r1, Object obj2, long j2);

    public static native Object n0113133(Object obj, int r1, Object obj2);

    public static native int n01131331(Object obj, float f2, Object obj2, Object obj3);

    public static native long n01131332(Object obj, int r1, Object obj2, Object obj3);

    public static native long n01132(Object obj);

    public static native void n011320(Object obj, long j2);

    public static native void n0113210(Object obj, long j2, int r3);

    public static native Object n01132113(Object obj, long j2, int r3, boolean z);

    public static native void n01132222120(Object obj, double d2, double d3, double d4, double d5, int r9, long j2);

    public static native Object n011323(Object obj, long j2);

    public static native Object n0113231113(Object obj, long j2, Object obj2, int r4, int r5, int r6);

    public static native Object n011323113(Object obj, long j2, Object obj2, int r4, int r5);

    public static native Object n01133(Object obj);

    public static native void n011330(Object obj, Object obj2);

    public static native int n011331(Object obj, Object obj2);

    public static native void n0113310(Object obj, Object obj2, int r2);

    public static native boolean n0113311(Object obj, Object obj2, boolean z);

    public static native void n01133110(Object obj, Object obj2, int r2, int r3);

    public static native int n011331111(Object obj, Object obj2, int r2, int r3, int r4);

    public static native int n0113311111(Object obj, Object obj2, boolean z, boolean z2, int r4, boolean z3);

    public static native int n011331131(Object obj, Object obj2, int r2, int r3, Object obj3);

    public static native Object n011331333(Object obj, Object obj2, int r2, Object obj3, Object obj4);

    public static native int n0113313331(Object obj, Object obj2, int r2, Object obj3, Object obj4, Object obj5);

    public static native void n011332211220(Object obj, Object obj2, double d2, double d3, int r6, int r7, double d4, double d5);

    public static native void n0113322112230(Object obj, Object obj2, double d2, double d3, int r6, int r7, double d4, double d5, Object obj3);

    public static native Object n011333(Object obj, Object obj2);

    public static native void n0113330(Object obj, Object obj2, Object obj3);

    public static native int n0113331(Object obj, Object obj2, Object obj3);

    public static native int n011333111(Object obj, Object obj2, Object obj3, int r3, int r4);

    public static native int n0113331111111(Object obj, Object obj2, Object obj3, int r3, int r4, float f2, float f3, float f4, int r8);

    public static native int n0113331131(Object obj, Object obj2, Object obj3, int r3, int r4, Object obj4);

    public static native int n01133311331(Object obj, Object obj2, Object obj3, int r3, float f2, Object obj4, Object obj5);

    public static native long n01133312(Object obj, Object obj2, Object obj3, int r3);

    public static native int n011333131(Object obj, Object obj2, Object obj3, int r3, Object obj4);

    public static native Object n0113333(Object obj, Object obj2, Object obj3);

    public static native int n011333331(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static native void n01133333310(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int r6);

    public static native void pmark(Context context);

    public static native void rmark();

    public native synchronized void n11030(Object obj);

    public native synchronized boolean n110331(Object obj, Object obj2);

    public native void n1110();

    public native int n1111();

    public native void n11110(int r1);

    public native int n11111(int r1);

    public native void n111110(float f2, float f3);

    public native float n111111(int r1, float f2);

    public native void n1111110(int r1, int r2, boolean z);

    public native void n11111110(int r1, int r2, int r3, int r4);

    public native void n11111111111111210(int r1, int r2, float f2, float f3, float f4, float f5, int r7, float f6, float f7, float f8, float f9, long j2, int r14);

    public native Object n1111111113(int r1, int r2, int r3, int r4, int r5, int r6);

    public native void n111111111310(int r1, int r2, int r3, int r4, float f2, float f3, Object obj, int r8);

    public native void n1111111113110(int r1, int r2, int r3, int r4, float f2, float f3, Object obj, int r8, int r9);

    public native void n111111112110(int r1, float f2, float f3, float f4, float f5, long j2, int r8, float f6);

    public native boolean n1111111131(int r1, int r2, int r3, int r4, float f2, Object obj);

    public native long n1111112(int r1, int r2, int r3);

    public native void n11111130(float f2, float f3, float f4, Object obj);

    public native void n111111310(int r1, int r2, boolean z, Object obj, int r5);

    public native boolean n111111331(int r1, float f2, float f3, Object obj, Object obj2);

    public native void n1111130(int r1, int r2, Object obj);

    public native void n11111310(int r1, int r2, Object obj, int r4);

    public native void n111120(int r1, long j2);

    public native void n1111211111111111110(int r1, long j2, int r4, float f2, float f3, float f4, float f5, int r9, float f6, float f7, float f8, float f9, int r14, float f10, boolean z);

    public native long n111122(int r1, long j2);

    public native void n111130(int r1, Object obj);

    public native void n1111320(int r1, Object obj, long j2);

    public native void n1111330(int r1, Object obj, Object obj2);

    public native boolean n11113311(int r1, Object obj, Object obj2, int r4);

    public native Object n11113333(int r1, Object obj, Object obj2, Object obj3);

    public native long n1112();

    public native void n11120(long j2);

    public native boolean n11121(long j2);

    public native void n111210(long j2, int r3);

    public native int n111211(long j2, int r3);

    public native void n1112110(long j2, int r3, int r4);

    public native boolean n1112111(long j2, int r3, int r4);

    public native boolean n11121111(long j2, int r3, int r4, int r5);

    public native boolean n111211111(long j2, int r3, float f2, float f3, float f4);

    public native Object n1112111113(long j2, int r3, int r4, int r5, int r6, boolean z);

    public native void n11121111220(long j2, int r3, int r4, int r5, int r6, long j3, long j4);

    public native boolean n1112111131(long j2, int r3, int r4, int r5, int r6, Object obj);

    public native Object n11121113(long j2, int r3, int r4, int r5);

    public native int n111211131(long j2, int r3, int r4, int r5, Object obj);

    public native int n11121113131(long j2, int r3, int r4, int r5, Object obj, float f2, Object obj2);

    public native long n111211132(long j2, int r3, int r4, int r5, Object obj);

    public native boolean n1112111331(long j2, int r3, int r4, int r5, Object obj, Object obj2);

    public native Object n1112113(long j2, int r3, int r4);

    public native void n11121130(long j2, boolean z, int r4, Object obj);

    public native int n11121131(long j2, int r3, int r4, Object obj);

    public native long n11121132(long j2, int r3, int r4, Object obj);

    public native int n111211331(long j2, int r3, int r4, Object obj, Object obj2);

    public native int n11121133333311(long j2, int r3, int r4, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int r11);

    public native Object n111213(long j2, int r3);

    public native void n1112130(long j2, boolean z, Object obj);

    public native int n1112131(long j2, int r3, Object obj);

    public native void n11121330(long j2, int r3, Object obj, Object obj2);

    public native int n11121331(long j2, int r3, Object obj, Object obj2);

    public native long n11122(long j2);

    public native void n111220(long j2, long j3);

    public native int n111221(long j2, long j3);

    public native void n1112210(long j2, long j3, int r5);

    public native boolean n1112211(long j2, long j3, int r5);

    public native void n1112211110(double d2, double d3, float f2, float f3, float f4, int r8);

    public native Object n111221113(long j2, long j3, int r5, int r6, int r7);

    public native int n111221331(long j2, long j3, int r5, Object obj, Object obj2);

    public native boolean n1112221(long j2, double d2, double d3);

    public native boolean n11122211(long j2, double d2, double d3, int r7);

    public native boolean n111222111(long j2, long j3, long j4, int r7, int r8);

    public native boolean n1112221111331111111(long j2, double d2, double d3, float f2, float f3, float f4, float f5, Object obj, Object obj2, int r13, int r14, int r15, int r16, int r17, float f6);

    public native Object n11122213(long j2, double d2, double d3, int r7);

    public native Object n111222133(long j2, long j3, long j4, boolean z, Object obj);

    public native boolean n11122221(long j2, double d2, double d3, double d4);

    public native void n11122222220(long j2, double d2, double d3, double d4, double d5, double d6, double d7);

    public native void n1112230(long j2, long j3, Object obj);

    public native Object n11123(long j2);

    public native void n111230(long j2, Object obj);

    public native boolean n111231(long j2, Object obj);

    public native void n1112310(long j2, Object obj, boolean z);

    public native int n1112311(long j2, Object obj, int r4);

    public native float n11123111(long j2, Object obj, int r4, int r5);

    public native Object n11123113(long j2, Object obj, int r4, int r5);

    public native void n111231130(long j2, Object obj, boolean z, boolean z2, Object obj2);

    public native int n11123113323333131(long j2, Object obj, int r4, int r5, Object obj2, Object obj3, double d2, Object obj4, Object obj5, Object obj6, Object obj7, int r14, Object obj8);

    public native int n111231133233333131(long j2, Object obj, int r4, int r5, Object obj2, Object obj3, double d2, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int r15, Object obj9);

    public native int n1112311332333333131(long j2, Object obj, int r4, int r5, Object obj2, Object obj3, double d2, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, int r16, Object obj10);

    public native long n111232(long j2, Object obj);

    public native boolean n1112321(long j2, Object obj, double d2);

    public native int n11123211(long j2, Object obj, long j3, int r6);

    public native double n1112322(long j2, Object obj, double d2);

    public native int n111232331(long j2, Object obj, double d2, Object obj2, Object obj3);

    public native int n11123233131(long j2, Object obj, double d2, Object obj2, Object obj3, int r8, Object obj4);

    public native Object n111233(long j2, Object obj);

    public native void n1112330(long j2, Object obj, Object obj2);

    public native boolean n1112331(long j2, Object obj, Object obj2);

    public native boolean n11123311(long j2, Object obj, Object obj2, boolean z);

    public native boolean n111233221(long j2, Object obj, Object obj2, long j3, long j4);

    public native Object n1112333(long j2, Object obj, Object obj2);

    public native boolean n11123331111(long j2, Object obj, Object obj2, Object obj3, int r6, int r7, int r8);

    public native boolean n111233333331111111111(long j2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int r10, int r11, int r12, int r13, int r14, int r15, int r16, boolean z, boolean z2);

    public native boolean n1112333333331(long j2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8);

    public native void n111233333333330(long j2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10);

    public native Object n1113();

    public native void n11130(Object obj);

    public native int n11131(Object obj);

    public native void n111310(Object obj, int r2);

    public native void n1113110(Object obj, int r2, int r3);

    public native Object n111313(Object obj, int r2);

    public native void n1113130(Object obj, boolean z, Object obj2);

    public native void n111313110(Object obj, int r2, Object obj2, int r4, int r5);

    public native void n111322110(Object obj, long j2, long j3, int r6, int r7);

    public native int n1113231(Object obj, long j2, Object obj2);

    public native Object n11133(Object obj);

    public native void n111330(Object obj, Object obj2);

    public native boolean n111331(Object obj, Object obj2);

    public native void n1113310(Object obj, Object obj2, float f2);

    public native void n11133110(Object obj, Object obj2, boolean z, int r4);

    public native int n111331111(Object obj, Object obj2, int r3, int r4, int r5);

    public native Object n1113311113(Object obj, Object obj2, int r3, int r4, int r5, int r6);

    public native void n11133111330(Object obj, Object obj2, int r3, int r4, int r5, Object obj3, Object obj4);

    public native Object n111333(Object obj, Object obj2);

    public native void n1113330(Object obj, Object obj2, Object obj3);

    public native void n11133310(Object obj, Object obj2, Object obj3, int r4);

    public native Object n1113333(Object obj, Object obj2, Object obj3);

    public static String getSoPath1() {
        return f;
    }

    public static String getSoPath2() {
        return g;
    }

    public static String getDir() {
        return h;
    }

    public static Context getAppContext() {
        return d;
    }

    public static Context getOrigApplicationContext(Context context) {
        if (context == a) {
            return b;
        }
        return context;
    }

    private static Application a(Context context) {
        ClassLoader classLoader;
        Class<?> clsLoadClass;
        try {
            if (b == null && (classLoader = context.getClassLoader()) != null && (clsLoadClass = classLoader.loadClass(strEntryApplication)) != null) {
                b = (Application) clsLoadClass.newInstance();
            }
        } catch (Exception e2) {
        }
        return b;
    }

    public static void ChangeTopApplication() {
        try {
            interface7(b, a.getBaseContext());
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // android.app.Application
    public final void onCreate() {
        System.currentTimeMillis();
        super.onCreate();
        ChangeTopApplication();
        if (b != null) {
            b.onCreate();
        }
        interface21(b);
        ?? r5 = this;
        if (b != null) {
            r5 = b;
        }
        Context context = d;
        if (r5 != 0 && context != null && a.a(context)) {
            try {
                ?? declaredMethod = Class.forName(a.a("s\u007f}>zw>rx>Bu`\u007fbdcDy}u")).getDeclaredMethod(a.a("BuwycdubQsdyfydiSq||Rqs{c"), Application.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, new Object[]{r5});
            } catch (Exception e2) {
            }
        }
    }

    @Override // android.content.ContextWrapper
    protected final void attachBaseContext(Context context) throws Throwable {
        boolean zA;
        System.currentTimeMillis();
        super.attachBaseContext(context);
        a.b();
        d = context;
        if (a == null) {
            a = this;
        }
        if (b == null) {
            Boolean boolValueOf = Boolean.valueOf(a.a());
            Boolean bool = false;
            Boolean bool2 = false;
            if (Build.CPU_ABI.contains("64") || Build.CPU_ABI2.contains("64")) {
                bool = true;
            }
            if (Build.CPU_ABI.contains("mips") || Build.CPU_ABI2.contains("mips")) {
                bool2 = true;
            }
            if (boolValueOf.booleanValue() && needX86Bridge) {
                System.loadLibrary("X86Bridge");
            }
            if (loadFromLib) {
                if (boolValueOf.booleanValue() && !needX86Bridge) {
                    System.loadLibrary("jiagu_x86");
                } else {
                    System.loadLibrary("jiagu");
                }
            } else {
                String absolutePath = context.getFilesDir().getParentFile().getAbsolutePath();
                try {
                    absolutePath = context.getFilesDir().getParentFile().getCanonicalPath();
                } catch (Exception e2) {
                }
                String str = absolutePath + "/.jiagu";
                i = a(str, bool.booleanValue(), bool2.booleanValue());
                e = a(str, false, false);
                f = str + File.separator + e;
                g = str + File.separator + i;
                h = str;
                if (bool2.booleanValue()) {
                    a.a(context, c + "_mips.so", str, e);
                } else if (boolValueOf.booleanValue() && !needX86Bridge) {
                    a.a(context, c + "_x86.so", str, e);
                } else {
                    a.a(context, c + ".so", str, e);
                }
                if (bool.booleanValue() && !bool2.booleanValue()) {
                    if (boolValueOf.booleanValue() && !needX86Bridge) {
                        zA = a.a(context, c + "_x64.so", str, i);
                    } else {
                        zA = a.a(context, c + "_a64.so", str, i);
                    }
                    if (zA) {
                        System.load(str + "/" + i);
                    } else {
                        System.load(str + "/" + e);
                    }
                } else {
                    System.load(str + "/" + e);
                }
            }
        }
        DtcLoader.init();
        interface5(a);
        if (b == null) {
            b = a(context);
            if (b != null) {
                try {
                    Method declaredMethod = Application.class.getDeclaredMethod("attach", Context.class);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(b, context);
                    }
                    interface8(b, context);
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException("Failed to call attachBaseContext.", e3);
                }
            }
            System.exit(1);
        }
    }

    private static String a(String str, boolean z, boolean z2) {
        String str2 = c;
        if (Build.VERSION.SDK_INT < 23) {
            str2 = str2 + str.hashCode();
        }
        if (z && !z2) {
            return str2 + "_64.so";
        }
        return str2 + ".so";
    }

    public static String getString2(int r3) {
        String strInterface14 = j.get(Integer.valueOf(r3));
        if (strInterface14 == null) {
            strInterface14 = interface14(r3);
            j.put(Integer.valueOf(r3), strInterface14);
        }
        if (strInterface14 != null && returnIntern) {
            return strInterface14.intern();
        }
        return strInterface14;
    }

    public static String getString2(String str) {
        try {
            return getString2(Integer.parseInt(str));
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean isX86Arch() {
        return a.a();
    }

    public static void put(Object obj, String[] strArr) {
        String canonicalName = obj.getClass().getCanonicalName();
        Set<String> set = perm.get(canonicalName);
        if (set != null) {
            set.addAll(Arrays.asList(strArr));
            return;
        }
        Set<String> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Collections.addAll(setNewSetFromMap, strArr);
        Set<String> setPut = perm.put(canonicalName, setNewSetFromMap);
        if (setPut != null) {
            setPut.addAll(Arrays.asList(strArr));
        }
    }
}
