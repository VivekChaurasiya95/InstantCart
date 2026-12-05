package kotlin.jvm.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import androidx.cardview.widget.CardView;
import androidx.compose.runtime.i0;
import androidx.compose.ui.node.w1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.font.b0;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.e0;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.common.collect.a1;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.api.common.WanType;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.squareup.wire.internal.MathMethodsKt;
import in.juspay.hyperupi.UPIConstants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.text.StringsKt;
import kotlin.time.Instant;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonEncodingException;
import okio.SegmentedByteString;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.commons.utils.gson.a f87443a;
    public static in.swiggy.android.commons.utils.gson.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.commons.utils.gson.b f87444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.commons.utils.gson.b f87445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f87446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f87447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f87448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f87449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f87450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f87451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f87452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f87453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Intent f87454m;
    public static long n;
    public static long o;
    public static Long p;

    public static int A(List list, InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new com.bumptech.glide.load.resource.bitmap.v(inputStream, hVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                int iA = ((com.bumptech.glide.load.c) list.get(i2)).a(inputStream, hVar);
                inputStream.reset();
                if (iA != -1) {
                    return iA;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return -1;
    }

    public static File B(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static ImageHeaderParser$ImageType C(List list, InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new com.bumptech.glide.load.resource.bitmap.v(inputStream, hVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = ((com.bumptech.glide.load.c) list.get(i2)).d(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeD;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType D(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = ((com.bumptech.glide.load.c) list.get(i2)).b(byteBuffer);
                com.bumptech.glide.util.b.c(byteBuffer);
                if (imageHeaderParser$ImageTypeB != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeB;
                }
            } catch (Throwable th) {
                com.bumptech.glide.util.b.c(byteBuffer);
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static androidx.sqlite.db.framework.b E(androidx.appcompat.app.w wVar, SQLiteDatabase sQLiteDatabase) {
        wVar.getClass();
        sQLiteDatabase.getClass();
        androidx.sqlite.db.framework.b bVar = (androidx.sqlite.db.framework.b) wVar.f330a;
        if (bVar != null && Intrinsics.e(bVar.f12000a, sQLiteDatabase)) {
            return bVar;
        }
        androidx.sqlite.db.framework.b bVar2 = new androidx.sqlite.db.framework.b(sQLiteDatabase);
        wVar.f330a = bVar2;
        return bVar2;
    }

    public static final boolean F(androidx.compose.ui.text.h hVar) {
        int length = hVar.b.length();
        List list = hVar.f8469a;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) list.get(i2);
                if ((fVar.f8400a instanceof androidx.compose.ui.text.v) && androidx.compose.ui.text.i.c(0, length, fVar.b, fVar.f8401c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void G(w1 w1Var, String str) {
        w1Var.p(w1Var.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static boolean H() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static Boolean I(PackageManager packageManager, String str) {
        boolean z = false;
        try {
            packageManager.getPackageInfo(str, 0);
            z = true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return Boolean.valueOf(z);
    }

    public static boolean J(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        return (context == null || (activeNetwork = (connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3) && !networkCapabilities.hasTransport(2))) ? false : true;
    }

    public static void K(Activity activity, String str) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) HomeActivity.class);
        intent.addFlags(MessageValidator.MAX_MESSAGE_LEN);
        intent.putExtra("launchReferrer", str);
        activity.startActivity(intent);
    }

    public static final CharSequence L(int i2, CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sbY = androidx.camera.camera2.internal.l.y(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                sbY.append(charSequence.subSequence(i3, i4).toString());
                sbY.append(str2);
                return sbY.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static MappedByteBuffer M(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static final String N(String str, Number number) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return androidx.camera.camera2.internal.l.v(sb, str != null ? defpackage.w.D(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static final int O(Resources.Theme theme, int i2) {
        theme.getClass();
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static Instant P(CharSequence charSequence) {
        charSequence.getClass();
        return kotlin.time.m.b(charSequence).toInstant();
    }

    public static Spanned Q(String str) {
        try {
            return Html.fromHtml(str, 0);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final int R(int i2, Context context, Resources.Theme theme) {
        context.getClass();
        theme.getClass();
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static final int S(Context context, int i2) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static final float T(Context context, int i2) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
        return dimension;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public static final int U(SegmentedByteString segmentedByteString, int i2) {
        int i3;
        int[] iArr = segmentedByteString.f88815f;
        int i4 = i2 + 1;
        int length = segmentedByteString.f88814e.length;
        iArr.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (i6 <= i5) {
            i3 = (i6 + i5) >>> 1;
            int i7 = iArr[i3];
            if (i7 < i4) {
                i6 = i3 + 1;
            } else {
                if (i7 <= i4) {
                    if (i3 >= 0) {
                        return i3;
                    }
                    return ~i3;
                }
                i5 = i3 - 1;
            }
        }
        i3 = (-i6) - 1;
        if (i3 >= 0) {
            return i3;
        }
        return ~i3;
    }

    public static void V(RecyclerView recyclerView, HashMap map) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        Collection collection = (Collection) recyclerView.getTag(-201);
        in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) recyclerView.getTag(-202);
        androidx.activity.a.z(recyclerView.getTag(-203));
        in.swiggy.android.mvvm.recyclerview.adapter.c cVar = new in.swiggy.android.mvvm.recyclerview.adapter.c(map, collection);
        if (dVar != null) {
            cVar.f57897h = dVar;
        }
        recyclerView.setAdapter(cVar);
    }

    public static void W(View view, float f2) {
        view.setAlpha(f2);
    }

    public static void X(View view, int i2) {
        try {
            try {
                view.setBackgroundColor(view.getContext().getColor(i2));
            } catch (Throwable unused) {
                view.setBackgroundColor(0);
            }
        } catch (Throwable unused2) {
            view.setBackground(view.getContext().getDrawable(i2));
        }
    }

    public static void Y(View view, int i2) {
        try {
            view.setBackgroundColor(i2);
        } catch (Exception unused) {
            view.setBackgroundColor(0);
        }
    }

    public static void Z(CardView cardView, float f2) {
        cardView.setCardElevation(f2);
    }

    public static final androidx.compose.ui.autofill.f a(String str) {
        return new androidx.compose.ui.autofill.f(x0.b(str));
    }

    public static void a0(RecyclerView recyclerView, in.swiggy.android.mvvm.recyclerview.adapter.d dVar) {
        in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) recyclerView.getAdapter();
        if (cVar != null) {
            cVar.f57897h = dVar;
        }
        recyclerView.setTag(-202, dVar);
    }

    public static final JsonEncodingException b(String str, Number number) {
        return new JsonEncodingException(N(str, number), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
    }

    public static void b0(RecyclerView recyclerView, ObservableArrayList observableArrayList) {
        in.swiggy.android.mvvm.recyclerview.adapter.c cVar = (in.swiggy.android.mvvm.recyclerview.adapter.c) recyclerView.getAdapter();
        if (cVar != null) {
            cVar.z(observableArrayList);
        }
        recyclerView.setTag(-201, observableArrayList);
    }

    public static final JsonEncodingException c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        String str = "Value of type '" + serialDescriptor.i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptor.d() + '\'';
        serialDescriptor.i();
        return new JsonEncodingException(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static void c0(int i2, ViewGroup viewGroup) {
        viewGroup.getLayoutParams().height = i2;
        viewGroup.requestLayout();
    }

    public static void d(View view, int i2) {
        view.setTag(-14326, Integer.valueOf(i2));
        view.setVisibility(i2);
    }

    public static void d0(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void e(View view, Boolean bool) {
        int i2 = (bool == null || !bool.booleanValue()) ? 8 : 0;
        view.setTag(-14326, Integer.valueOf(i2));
        view.setVisibility(i2);
    }

    public static void e0(View view, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, (int) f2);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean f(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static void f0(View view, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, (int) f2, marginLayoutParams.bottomMargin);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean g(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zH = h(inputStreamOpenRawResource, file);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zH;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static void g0(View view, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins((int) f2, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean h(InputStream inputStream, File file) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 != -1) {
                            fileOutputStream2.write(bArr, 0, i2);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void h0(View view, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, (int) f2, marginLayoutParams.bottomMargin);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final File i(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static void i0(View view, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins((int) f2, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final float j(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        return ((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getDimension(i2) / ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).l0();
    }

    public static void j0(View view, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (int) f2, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final float k(float f2, Context context) {
        context.getClass();
        return context.getResources().getDisplayMetrics().density * f2;
    }

    public static void k0(int i2, ViewGroup viewGroup) {
        viewGroup.getLayoutParams().width = i2;
        viewGroup.requestLayout();
    }

    public static void l(Object obj, String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.a0 a0Var) {
        existingPeriodicWorkPolicy.getClass();
        a0Var.getClass();
        if (!(obj instanceof androidx.work.multiprocess.p)) {
            if (obj instanceof e0) {
                ((e0) obj).b(str, existingPeriodicWorkPolicy, a0Var);
            }
        } else {
            RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) ((androidx.work.multiprocess.p) obj);
            if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE) {
                androidx.work.multiprocess.k.a(remoteWorkManagerClient.f(new androidx.camera.camera2.interop.d(12, a0Var, str)), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient.f12853d);
            } else {
                remoteWorkManagerClient.e(remoteWorkManagerClient.f12852c.d(str, existingPeriodicWorkPolicy, a0Var));
            }
        }
    }

    public static void l0(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void m(Object obj, String str, ExistingWorkPolicy existingWorkPolicy, androidx.work.u uVar) {
        existingWorkPolicy.getClass();
        uVar.getClass();
        if (obj instanceof androidx.work.multiprocess.p) {
            ((androidx.work.multiprocess.p) obj).b(str, existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c(str, existingWorkPolicy, uVar);
        }
    }

    public static void m0(View view, io.reactivex.functions.a aVar) {
        view.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 2));
    }

    public static a1 n(Object[] objArr, int i2, int i3) {
        com.google.android.gms.dynamite.f.K(i2 >= 0);
        com.google.android.gms.dynamite.f.Q(0, i2, objArr.length);
        com.google.android.gms.dynamite.f.P(i3, i2);
        return i2 == 0 ? a1.f23018d : new a1(objArr, i2, i3);
    }

    public static void n0(WebView webView, String str, int i2, boolean z, boolean z2) {
        String url = webView.getUrl();
        if (z) {
            if (i2 > 0 || z2) {
                if ((url == null || url.isEmpty()) && str != null && !str.isEmpty()) {
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(str);
                } else {
                    if (z2 || str == null || str.isEmpty()) {
                        return;
                    }
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(str);
                }
            }
        }
    }

    public static final String o(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i2 >= 0) {
            sb.append("Unexpected JSON token at offset " + i2 + ComposeSessionReplayConstants.Formats.COLON_SPACE);
        }
        sb.append(str);
        if (str2 != null && !StringsKt.T(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !StringsKt.T(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static boolean o0(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("use_remote_work");
        boolean zO = com.facebook.appevents.j.O("true", true);
        if (value == null) {
            return zO;
        }
        if (StringsKt.T(value)) {
            return false;
        }
        return com.facebook.appevents.j.O(value, zO);
    }

    public static Instant p(long j2, long j3) {
        long j4 = j3 / MathMethodsKt.NANOS_PER_SECOND;
        if ((j3 ^ MathMethodsKt.NANOS_PER_SECOND) < 0 && j4 * MathMethodsKt.NANOS_PER_SECOND != j3) {
            j4--;
        }
        long j5 = j2 + j4;
        if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
            return j2 > 0 ? Instant.f87570d : Instant.f87569c;
        }
        if (j5 < -31557014167219200L) {
            return Instant.f87569c;
        }
        if (j5 > 31556889864403199L) {
            return Instant.f87570d;
        }
        long j6 = j3 % MathMethodsKt.NANOS_PER_SECOND;
        return new Instant(j5, (int) (j6 + ((((j6 ^ MathMethodsKt.NANOS_PER_SECOND) & ((-j6) | j6)) >> 63) & MathMethodsKt.NANOS_PER_SECOND)));
    }

    public static void p0(Activity activity) {
        View viewA;
        int iHashCode = activity.hashCode();
        HashMap map = com.facebook.appevents.suggestedevents.e.f16229d;
        HashMap map2 = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.suggestedevents.e.class)) {
            try {
                map2 = com.facebook.appevents.suggestedevents.e.f16229d;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.suggestedevents.e.class);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object eVar = map2.get(numValueOf);
        if (eVar == null) {
            eVar = new com.facebook.appevents.suggestedevents.e(activity);
            map2.put(numValueOf, eVar);
        }
        com.facebook.appevents.suggestedevents.e eVar2 = (com.facebook.appevents.suggestedevents.e) eVar;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(com.facebook.appevents.suggestedevents.e.class)) {
            return;
        }
        try {
            if (set.contains(eVar2)) {
                return;
            }
            try {
                if (!eVar2.f16231c.getAndSet(true) && (viewA = com.facebook.appevents.internal.e.A((Activity) eVar2.f16230a.get())) != null) {
                    ViewTreeObserver viewTreeObserver = viewA.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(eVar2);
                        eVar2.a();
                        return;
                    }
                    return;
                    com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.suggestedevents.e.class);
                }
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, eVar2);
            }
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.suggestedevents.e.class);
        }
    }

    public static final String[] q(androidx.compose.ui.autofill.q qVar) {
        qVar.getClass();
        return (String[]) ((androidx.compose.ui.autofill.f) qVar).b.toArray(new String[0]);
    }

    public static void q0(Activity activity) {
        View viewA;
        int iHashCode = activity.hashCode();
        HashMap map = com.facebook.appevents.suggestedevents.e.f16229d;
        HashMap map2 = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.suggestedevents.e.class)) {
            try {
                map2 = com.facebook.appevents.suggestedevents.e.f16229d;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.suggestedevents.e.class);
            }
        }
        com.facebook.appevents.suggestedevents.e eVar = (com.facebook.appevents.suggestedevents.e) map2.remove(Integer.valueOf(iHashCode));
        if (eVar != null) {
            Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
            if (set.contains(com.facebook.appevents.suggestedevents.e.class)) {
                return;
            }
            try {
                if (!set.contains(eVar)) {
                    try {
                        if (eVar.f16231c.getAndSet(false) && (viewA = com.facebook.appevents.internal.e.A((Activity) eVar.f16230a.get())) != null) {
                            ViewTreeObserver viewTreeObserver = viewA.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnGlobalLayoutListener(eVar);
                            }
                        }
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, eVar);
                    }
                }
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.suggestedevents.e.class);
            }
        }
    }

    public static in.swiggy.android.commons.utils.gson.c r() {
        if (f87444c == null) {
            f87444c = new in.swiggy.android.commons.utils.gson.b(0);
        }
        return f87444c;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public static final Object r0(int i2, Object obj, b0 b0Var, androidx.compose.ui.text.font.t tVar, int i3) {
        boolean z;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z2 = false;
        if ((i2 & 1) == 0 || Intrinsics.e(b0Var.b, tVar)) {
            z = false;
        } else {
            androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.b;
            if (tVar.compareTo(in.swiggy.android.instamart_widgets.di.b.A()) < 0 || b0Var.b.compareTo(in.swiggy.android.instamart_widgets.di.b.A()) >= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z3 = ((i2 & 2) == 0 || i3 == b0Var.f8415c) ? false : true;
        if (!z3 && !z) {
            return obj;
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (z3 && i3 == 1) {
                z2 = true;
            }
            return Typeface.create((Typeface) obj, in.swiggy.android.instamart_widgets.di.b.B(z, z2));
        }
        int i4 = z ? tVar.f8460a : b0Var.b.f8460a;
        if (!z3 ? b0Var.f8415c == 1 : i3 == 1) {
            z2 = true;
        }
        return androidx.compose.foundation.text.contextmenu.internal.z.m((Typeface) obj, i4, z2);
    }

    public static String s(int i2, int i3, Context context, String str) {
        BusinessLine businessLine = BusinessLine.Food;
        in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
        context.getClass();
        businessLine.getClass();
        return in.swiggy.android.commons.utils.imageutil.g.j(context, str, i3, i2, false, false, false, businessLine, false, false, 1536);
    }

    public static final ThemeColorMode s0(Context context) {
        context.getClass();
        in.swiggy.android.dls.theme.a aVar = ThemeColorMode.Companion;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.themeColorMode});
        typedArrayObtainStyledAttributes.getClass();
        ThemeColorMode.Companion.getClass();
        ThemeColorMode themeColorMode = ThemeColorMode.VALUES[typedArrayObtainStyledAttributes.getInt(0, 0)];
        typedArrayObtainStyledAttributes.recycle();
        return themeColorMode;
    }

    public static in.swiggy.android.commons.utils.gson.c t() {
        if (f87443a == null) {
            in.swiggy.android.commons.utils.gson.a aVar = new in.swiggy.android.commons.utils.gson.a();
            aVar.f31976a = new Gson();
            f87443a = aVar;
        }
        return f87443a;
    }

    public static in.swiggy.android.commons.utils.gson.c u() {
        if (b == null) {
            in.swiggy.android.commons.utils.gson.a aVar = new in.swiggy.android.commons.utils.gson.a();
            GsonBuilder gsonBuilder = new GsonBuilder();
            in.swiggy.android.commons.shared.a aVar2 = new in.swiggy.android.commons.shared.a();
            Class cls = Boolean.TYPE;
            gsonBuilder.registerTypeAdapter(cls, aVar2);
            gsonBuilder.registerTypeAdapter(Boolean.class, aVar2);
            gsonBuilder.registerTypeAdapter(cls, aVar2);
            aVar.f31976a = gsonBuilder.create();
            b = aVar;
        }
        return b;
    }

    public static final Haptic v(Context context, AttributeSet attributeSet, Haptic haptic) {
        context.getClass();
        haptic.getClass();
        if (attributeSet == null) {
            return haptic;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.dls.r.HapticAttrs);
        typedArrayObtainStyledAttributes.getClass();
        int i2 = typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.HapticAttrs_hapticType, Haptic.getEntries().indexOf(haptic));
        typedArrayObtainStyledAttributes.recycle();
        return (Haptic) Haptic.getEntries().get(i2);
    }

    public static String w() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (hostAddress.indexOf(58) < 0) {
                            return hostAddress;
                        }
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static com.moengage.core.internal.featureusage.c x(Context context, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        tVar.getClass();
        return (com.moengage.core.internal.featureusage.c) com.moengage.core.internal.featureusage.c.f24106e.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(tVar, context, 4));
    }

    public static Object y(Context context, boolean z) {
        context.getClass();
        if (z) {
            return androidx.work.multiprocess.p.c(context);
        }
        androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
        qVarE.getClass();
        return qVarE;
    }

    public static String z(Context context) {
        if (context == null) {
            return "Not Found";
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "-";
        }
        if (activeNetworkInfo.getType() == 1) {
            return UPIConstants.WIFI;
        }
        if (activeNetworkInfo.getType() != 0) {
            return "?";
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype == 20) {
            return "5G";
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return WanType.LTE;
            default:
                return "Not Found";
        }
    }
}
