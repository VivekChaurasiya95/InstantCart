package in.swiggy.android.network.interceptors;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.d1;
import androidx.compose.foundation.text.t0;
import androidx.compose.ui.platform.t1;
import androidx.core.view.d2;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.bumptech.glide.load.model.c0;
import com.bumptech.glide.load.model.e0;
import com.bumptech.glide.load.model.h0;
import com.facebook.appevents.codeless.internal.PathComponent$MatchBitmaskType;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f60257a;
    public static in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Long f60258c;

    public static void A(View view, float f2) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), w(f2));
    }

    public static void B(View view, float f2) {
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), w(f2), view.getPaddingBottom());
    }

    public static void C(View view, float f2) {
        view.setPadding(w(f2), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static void D(View view, float f2) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), w(f2), view.getPaddingBottom());
    }

    public static void E(View view, float f2) {
        view.setPaddingRelative(w(f2), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    public static void F(View view, float f2) {
        view.setPadding(view.getPaddingLeft(), w(f2), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static final void G(int i2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i2);
        sb.append(", message: ".concat(str));
        throw new SQLException(sb.toString());
    }

    public static void H(Throwable th) {
        if (com.google.android.play.core.appupdate.b.f22620c) {
            com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(th, 0));
        }
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static final kotlinx.serialization.json.j d(Decoder decoder) {
        decoder.getClass();
        kotlinx.serialization.json.j jVar = decoder instanceof kotlinx.serialization.json.j ? (kotlinx.serialization.json.j) decoder : null;
        if (jVar != null) {
            return jVar;
        }
        d2.n(kotlin.jvm.internal.q.a(decoder.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    public static final kotlinx.serialization.json.p e(Encoder encoder) {
        encoder.getClass();
        kotlinx.serialization.json.p pVar = encoder instanceof kotlinx.serialization.json.p ? (kotlinx.serialization.json.p) encoder : null;
        if (pVar != null) {
            return pVar;
        }
        d2.n(kotlin.jvm.internal.q.a(encoder.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
        return null;
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static com.bumptech.glide.j h(com.bumptech.glide.c cVar, List list, kotlin.jvm.internal.u uVar) {
        com.bumptech.glide.load.h fVar;
        com.bumptech.glide.load.h aVar;
        Class cls;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = cVar.f14980a;
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = cVar.f14982d;
        com.bumptech.glide.h hVar2 = cVar.f14981c;
        Context applicationContext = hVar2.getApplicationContext();
        androidx.appcompat.app.w wVar = hVar2.f15081h;
        com.bumptech.glide.j jVar = new com.bumptech.glide.j();
        com.bumptech.glide.load.resource.bitmap.k kVar = new com.bumptech.glide.load.resource.bitmap.k();
        androidx.appcompat.app.w wVar2 = jVar.f15100g;
        synchronized (wVar2) {
            ((ArrayList) wVar2.f330a).add(kVar);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            com.bumptech.glide.load.resource.bitmap.r rVar = new com.bumptech.glide.load.resource.bitmap.r();
            androidx.appcompat.app.w wVar3 = jVar.f15100g;
            synchronized (wVar3) {
                ((ArrayList) wVar3.f330a).add(rVar);
            }
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = jVar.e();
        com.bumptech.glide.load.resource.gif.a aVar2 = new com.bumptech.glide.load.resource.gif.a(applicationContext, arrayListE, bVar, hVar);
        com.bumptech.glide.load.h b0Var = new com.bumptech.glide.load.resource.bitmap.b0(bVar, new com.google.android.material.shape.e(14));
        com.bumptech.glide.load.resource.bitmap.n nVar = new com.bumptech.glide.load.resource.bitmap.n(jVar.e(), resources.getDisplayMetrics(), bVar, hVar);
        if (i2 < 28 || !((Map) wVar.f330a).containsKey(com.bumptech.glide.d.class)) {
            fVar = new com.bumptech.glide.load.resource.bitmap.f(nVar, 0);
            aVar = new com.bumptech.glide.load.resource.bitmap.a(2, nVar, hVar);
        } else {
            aVar = new com.bumptech.glide.load.resource.bitmap.g(1);
            fVar = new com.bumptech.glide.load.resource.bitmap.g(0);
        }
        if (i2 >= 28) {
            jVar.d("Animation", InputStream.class, Drawable.class, new com.bumptech.glide.load.resource.drawable.b(new com.bumptech.glide.load.resource.drawable.c(arrayListE, hVar), 1));
            jVar.d("Animation", ByteBuffer.class, Drawable.class, new com.bumptech.glide.load.resource.drawable.b(new com.bumptech.glide.load.resource.drawable.c(arrayListE, hVar), 0));
        }
        com.bumptech.glide.load.h fVar2 = new com.bumptech.glide.load.resource.drawable.f(applicationContext);
        com.bumptech.glide.load.resource.bitmap.c cVar2 = new com.bumptech.glide.load.resource.bitmap.c(hVar);
        com.bumptech.glide.load.resource.transcode.a pVar = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p(2);
        com.bumptech.glide.load.resource.transcode.a dVar = new com.bumptech.glide.load.resource.transcode.d(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        jVar.a(ByteBuffer.class, new com.bumptech.glide.load.model.e(0));
        jVar.a(InputStream.class, new androidx.appcompat.app.v(hVar, 19));
        jVar.d("Bitmap", ByteBuffer.class, Bitmap.class, fVar);
        jVar.d("Bitmap", InputStream.class, Bitmap.class, aVar);
        String str = Build.FINGERPRINT;
        if ("robolectric".equals(str)) {
            cls = ParcelFileDescriptor.class;
        } else {
            com.bumptech.glide.load.h fVar3 = new com.bumptech.glide.load.resource.bitmap.f(nVar, 1);
            cls = ParcelFileDescriptor.class;
            jVar.d("Bitmap", cls, Bitmap.class, fVar3);
        }
        jVar.d("Bitmap", cls, Bitmap.class, b0Var);
        jVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.b0(bVar, new com.google.android.material.shape.e(13)));
        com.bumptech.glide.load.model.w wVar4 = e0.b;
        jVar.c(Bitmap.class, Bitmap.class, wVar4);
        jVar.d("Bitmap", Bitmap.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.y(0));
        jVar.b(Bitmap.class, cVar2);
        jVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, fVar));
        jVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, aVar));
        jVar.d("BitmapDrawable", cls, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, b0Var));
        jVar.b(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(bVar, cVar2));
        jVar.d("Animation", InputStream.class, com.bumptech.glide.load.resource.gif.b.class, new com.bumptech.glide.integration.avif.b(arrayListE, aVar2, hVar));
        jVar.d("Animation", ByteBuffer.class, com.bumptech.glide.load.resource.gif.b.class, aVar2);
        jVar.b(com.bumptech.glide.load.resource.gif.b.class, new com.moengage.pushbase.a(14));
        jVar.c(com.bumptech.glide.gifdecoder.a.class, com.bumptech.glide.gifdecoder.a.class, wVar4);
        jVar.d("Bitmap", com.bumptech.glide.gifdecoder.a.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.f(bVar, 2));
        jVar.d("legacy_append", Uri.class, Drawable.class, fVar2);
        jVar.d("legacy_append", Uri.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.a(1, fVar2, bVar));
        jVar.i(new com.bumptech.glide.load.data.g(2));
        int i3 = 3;
        jVar.c(File.class, ByteBuffer.class, new e0(i3));
        jVar.c(File.class, InputStream.class, new com.bumptech.glide.load.model.l(new com.bumptech.glide.load.model.e(i3)));
        int i4 = 2;
        jVar.d("legacy_append", File.class, File.class, new com.bumptech.glide.load.resource.bitmap.y(i4));
        jVar.c(File.class, cls, new com.bumptech.glide.load.model.l(new com.bumptech.glide.load.model.e(i4)));
        jVar.c(File.class, File.class, wVar4);
        jVar.i(new com.bumptech.glide.load.data.n(hVar));
        if (!"robolectric".equals(str)) {
            jVar.i(new com.bumptech.glide.load.data.g(1));
        }
        com.bumptech.glide.load.model.w jVar2 = new com.bumptech.glide.load.model.j(applicationContext, 2);
        com.bumptech.glide.load.model.w jVar3 = new com.bumptech.glide.load.model.j(applicationContext, 0);
        com.bumptech.glide.load.model.w jVar4 = new com.bumptech.glide.load.model.j(applicationContext, 1);
        Class cls2 = Integer.TYPE;
        jVar.c(cls2, InputStream.class, jVar2);
        jVar.c(Integer.class, InputStream.class, jVar2);
        jVar.c(cls2, AssetFileDescriptor.class, jVar3);
        jVar.c(Integer.class, AssetFileDescriptor.class, jVar3);
        jVar.c(cls2, Drawable.class, jVar4);
        jVar.c(Integer.class, Drawable.class, jVar4);
        jVar.c(Uri.class, InputStream.class, new com.bumptech.glide.load.model.j(applicationContext, 5));
        jVar.c(Uri.class, AssetFileDescriptor.class, new com.bumptech.glide.load.model.j(applicationContext, 4));
        com.bumptech.glide.load.model.w c0Var = new c0(2, resources);
        com.bumptech.glide.load.model.w c0Var2 = new c0(0, resources);
        com.bumptech.glide.load.model.w c0Var3 = new c0(1, resources);
        jVar.c(Integer.class, Uri.class, c0Var);
        jVar.c(cls2, Uri.class, c0Var);
        jVar.c(Integer.class, AssetFileDescriptor.class, c0Var2);
        jVar.c(cls2, AssetFileDescriptor.class, c0Var2);
        jVar.c(Integer.class, InputStream.class, c0Var3);
        jVar.c(cls2, InputStream.class, c0Var3);
        jVar.c(String.class, InputStream.class, new com.bumptech.glide.load.model.h(0));
        jVar.c(Uri.class, InputStream.class, new com.bumptech.glide.load.model.h(0));
        int i5 = 6;
        jVar.c(String.class, InputStream.class, new e0(i5));
        jVar.c(String.class, cls, new e0(5));
        jVar.c(String.class, AssetFileDescriptor.class, new e0(4));
        jVar.c(Uri.class, InputStream.class, new com.bumptech.glide.load.model.a(applicationContext.getAssets(), 1));
        jVar.c(Uri.class, AssetFileDescriptor.class, new com.bumptech.glide.load.model.a(applicationContext.getAssets(), 0));
        jVar.c(Uri.class, InputStream.class, new com.bumptech.glide.load.model.j(applicationContext, i5));
        int i6 = 7;
        jVar.c(Uri.class, InputStream.class, new com.bumptech.glide.load.model.j(applicationContext, i6));
        if (i2 >= 29) {
            jVar.c(Uri.class, InputStream.class, new com.bumptech.glide.load.model.stream.c(applicationContext, InputStream.class));
            jVar.c(Uri.class, cls, new com.bumptech.glide.load.model.stream.c(applicationContext, cls));
        }
        jVar.c(Uri.class, InputStream.class, new h0(contentResolver, 2));
        jVar.c(Uri.class, cls, new h0(contentResolver, 1));
        jVar.c(Uri.class, AssetFileDescriptor.class, new h0(contentResolver, 0));
        jVar.c(Uri.class, InputStream.class, new e0(i6));
        jVar.c(URL.class, InputStream.class, new com.bumptech.glide.load.model.stream.f());
        jVar.c(Uri.class, File.class, new com.bumptech.glide.load.model.j(applicationContext, 3));
        int i7 = 1;
        jVar.c(com.bumptech.glide.load.model.m.class, InputStream.class, new com.bumptech.glide.load.model.h(1));
        jVar.c(byte[].class, ByteBuffer.class, new e0(i7));
        jVar.c(byte[].class, InputStream.class, new e0(2));
        jVar.c(Uri.class, Uri.class, wVar4);
        jVar.c(Drawable.class, Drawable.class, wVar4);
        jVar.d("legacy_append", Drawable.class, Drawable.class, new com.bumptech.glide.load.resource.bitmap.y(i7));
        jVar.j(Bitmap.class, BitmapDrawable.class, new androidx.appcompat.app.w(resources));
        jVar.j(Bitmap.class, byte[].class, pVar);
        jVar.j(Drawable.class, byte[].class, new com.facebook.applinks.c(11, bVar, pVar, dVar));
        jVar.j(com.bumptech.glide.load.resource.gif.b.class, byte[].class, dVar);
        com.bumptech.glide.load.h b0Var2 = new com.bumptech.glide.load.resource.bitmap.b0(bVar, new com.moengage.firebase.a(13));
        jVar.d("legacy_append", ByteBuffer.class, Bitmap.class, b0Var2);
        jVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, b0Var2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
            try {
                okHttpGlideModule.a(applicationContext, cVar, jVar);
            } catch (AbstractMethodError e2) {
                kotlinx.io.a.l("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(okHttpGlideModule.getClass().getName()), e2);
                return null;
            }
        }
        if (uVar != null) {
            uVar.X(applicationContext, cVar, jVar);
        }
        return jVar;
    }

    public static final androidx.compose.ui.text.font.k i(Context context) {
        androidx.compose.ui.text.font.a aVar = new androidx.compose.ui.text.font.a();
        aVar.f8412a = context.getApplicationContext();
        return new androidx.compose.ui.text.font.k(aVar, new androidx.compose.ui.text.font.b(Build.VERSION.SDK_INT >= 31 ? androidx.compose.ui.text.font.u.f8461a.a(context) : 0));
    }

    public static final boolean j(long j2, long j3) {
        return j2 == j3;
    }

    public static final void k(androidx.sqlite.a aVar, String str) {
        aVar.getClass();
        str.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1(str);
        try {
            cVarU1.s1();
            com.google.android.gms.dynamite.f.S(cVarU1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public static int l(int i2, int i3) {
        if (i3 < 0) {
            kotlinx.io.a.d("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int iHighestOneBit = i2 + (i2 >> 1) + 1;
        if (iHighestOneBit < i3) {
            iHighestOneBit = Integer.highestOneBit(i3 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public static final long m(float f2, int i2, long j2, boolean z) {
        int i3 = ((z || i2 == 2 || i2 == 4 || i2 == 5) && androidx.compose.ui.unit.b.e(j2)) ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE;
        if (androidx.compose.ui.unit.b.k(j2) != i3) {
            i3 = kotlin.ranges.r.d(t0.m(f2), androidx.compose.ui.unit.b.k(j2), i3);
        }
        return com.facebook.appevents.f.r(0, i3, 0, androidx.compose.ui.unit.b.h(j2));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:45:0x011f  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:56:0x0158  */
    /* JADX WARN: Code duplicated, block: B:58:0x0165  */
    /* JADX WARN: Code duplicated, block: B:60:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01be  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.e(r10, r1) == false) goto L82;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x011f, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList n(View view, List list, int i2, int i3, String str) {
        String strG;
        String string;
        String strC;
        String strH;
        String strB;
        String string2;
        String strH2;
        String strJ;
        list.getClass();
        str.getClass();
        String str2 = str + FilenameUtils.EXTENSION_SEPARATOR + i3;
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            int i4 = 0;
            if (i2 >= list.size()) {
                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
            } else {
                com.facebook.appevents.codeless.internal.c cVar = (com.facebook.appevents.codeless.internal.c) list.get(i2);
                if (Intrinsics.e(cVar.a(), "..")) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof ViewGroup) {
                        ArrayList arrayListO = o((ViewGroup) parent);
                        int size = arrayListO.size();
                        while (i4 < size) {
                            arrayList.addAll(n((View) arrayListO.get(i4), list, i2 + 1, i4, str2));
                            i4++;
                        }
                    }
                } else {
                    if (Intrinsics.e(cVar.a(), CLConstants.DOT_SALT_DELIMETER)) {
                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                        return arrayList;
                    }
                    if (cVar.e() == -1 || i3 == cVar.e()) {
                        if (Intrinsics.e(view.getClass().getCanonicalName(), cVar.a())) {
                            if ((cVar.f() & PathComponent$MatchBitmaskType.ID.getValue()) > 0 || cVar.d() == view.getId()) {
                                if ((cVar.f() & PathComponent$MatchBitmaskType.TEXT.getValue()) > 0) {
                                    strH2 = cVar.h();
                                    strJ = com.facebook.appevents.codeless.internal.e.j(view);
                                    String strD = com.facebook.internal.x.D(com.facebook.internal.x.F0(strJ));
                                    if (Intrinsics.e(strH2, strJ) || Intrinsics.e(strH2, strD)) {
                                        if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                            strB = cVar.b();
                                            if (view.getContentDescription() == null) {
                                                string2 = "";
                                            } else {
                                                string2 = view.getContentDescription().toString();
                                            }
                                            String strD2 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                            if (Intrinsics.e(strB, string2) || Intrinsics.e(strB, strD2)) {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD3 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH) || Intrinsics.e(strC, strD3)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            string = view.getTag() != null ? view.getTag().toString() : "";
                                                            String strD4 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD5 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            }
                                        } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                            strC = cVar.c();
                                            strH = com.facebook.appevents.codeless.internal.e.h(view);
                                            String strD6 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                            if (Intrinsics.e(strC, strH)) {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD7 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD8 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        } else {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                strG = cVar.g();
                                                if (view.getTag() != null) {
                                                }
                                                String strD9 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                if (!Intrinsics.e(strG, string)) {
                                                }
                                            }
                                            if (i2 == list.size() - 1) {
                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                            }
                                        }
                                    }
                                } else {
                                    if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                        strB = cVar.b();
                                        if (view.getContentDescription() == null) {
                                            string2 = "";
                                        } else {
                                            string2 = view.getContentDescription().toString();
                                        }
                                        String strD10 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                        if (Intrinsics.e(strB, string2)) {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                strC = cVar.c();
                                                strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                String strD11 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                if (Intrinsics.e(strC, strH)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD12 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD13 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD14 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                            strC = cVar.c();
                                            strH = com.facebook.appevents.codeless.internal.e.h(view);
                                            String strD15 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                            if (Intrinsics.e(strC, strH)) {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD16 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD17 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        } else {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                strG = cVar.g();
                                                if (view.getTag() != null) {
                                                }
                                                String strD18 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                if (!Intrinsics.e(strG, string)) {
                                                }
                                            }
                                            if (i2 == list.size() - 1) {
                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                            }
                                        }
                                    } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                        strC = cVar.c();
                                        strH = com.facebook.appevents.codeless.internal.e.h(view);
                                        String strD19 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                        if (Intrinsics.e(strC, strH)) {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                strG = cVar.g();
                                                if (view.getTag() != null) {
                                                }
                                                String strD110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                if (!Intrinsics.e(strG, string)) {
                                                }
                                            }
                                            if (i2 == list.size() - 1) {
                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                            }
                                        } else {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                strG = cVar.g();
                                                if (view.getTag() != null) {
                                                }
                                                String strD111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                if (!Intrinsics.e(strG, string)) {
                                                }
                                            }
                                            if (i2 == list.size() - 1) {
                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                            }
                                        }
                                    } else {
                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                            strG = cVar.g();
                                            if (view.getTag() != null) {
                                            }
                                            String strD112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                            if (!Intrinsics.e(strG, string)) {
                                            }
                                        }
                                        if (i2 == list.size() - 1) {
                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                        }
                                    }
                                }
                            }
                        } else if (androidx.compose.ui.unit.a.C(".*android\\..*", cVar.a())) {
                            List listSplit$default = StringsKt__StringsKt.split$default(cVar.a(), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null);
                            if (!listSplit$default.isEmpty()) {
                                if (view.getClass().getSimpleName().equals((String) androidx.camera.camera2.internal.l.h(1, listSplit$default))) {
                                    if ((cVar.f() & PathComponent$MatchBitmaskType.ID.getValue()) > 0) {
                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TEXT.getValue()) > 0) {
                                            strH2 = cVar.h();
                                            strJ = com.facebook.appevents.codeless.internal.e.j(view);
                                            String strD20 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strJ));
                                            if (Intrinsics.e(strH2, strJ)) {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                                    strB = cVar.b();
                                                    if (view.getContentDescription() == null) {
                                                        string2 = "";
                                                    } else {
                                                        string2 = view.getContentDescription().toString();
                                                    }
                                                    String strD113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                                    if (Intrinsics.e(strB, string2)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                            strC = cVar.c();
                                                            strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                            String strD114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                            if (Intrinsics.e(strC, strH)) {
                                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                    strG = cVar.g();
                                                                    if (view.getTag() != null) {
                                                                    }
                                                                    String strD115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                    if (!Intrinsics.e(strG, string)) {
                                                                    }
                                                                }
                                                                if (i2 == list.size() - 1) {
                                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                                }
                                                            } else {
                                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                    strG = cVar.g();
                                                                    if (view.getTag() != null) {
                                                                    }
                                                                    String strD116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                    if (!Intrinsics.e(strG, string)) {
                                                                    }
                                                                }
                                                                if (i2 == list.size() - 1) {
                                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                                }
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                        strC = cVar.c();
                                                        strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                        String strD118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                        if (Intrinsics.e(strC, strH)) {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD1110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD1111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD1112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD1113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD1114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD1115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                                    strB = cVar.b();
                                                    if (view.getContentDescription() == null) {
                                                        string2 = "";
                                                    } else {
                                                        string2 = view.getContentDescription().toString();
                                                    }
                                                    String strD1116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                                    if (Intrinsics.e(strB, string2)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                            strC = cVar.c();
                                                            strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                            String strD1117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                            if (Intrinsics.e(strC, strH)) {
                                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                    strG = cVar.g();
                                                                    if (view.getTag() != null) {
                                                                    }
                                                                    String strD1118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                    if (!Intrinsics.e(strG, string)) {
                                                                    }
                                                                }
                                                                if (i2 == list.size() - 1) {
                                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                                }
                                                            } else {
                                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                    strG = cVar.g();
                                                                    if (view.getTag() != null) {
                                                                    }
                                                                    String strD1119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                    if (!Intrinsics.e(strG, string)) {
                                                                    }
                                                                }
                                                                if (i2 == list.size() - 1) {
                                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                                }
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD11110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                        strC = cVar.c();
                                                        strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                        String strD11111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                        if (Intrinsics.e(strC, strH)) {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD11112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD11113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD11114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD11115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD11116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD11117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD11118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            }
                                        } else {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                                strB = cVar.b();
                                                if (view.getContentDescription() == null) {
                                                    string2 = "";
                                                } else {
                                                    string2 = view.getContentDescription().toString();
                                                }
                                                String strD11119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                                if (Intrinsics.e(strB, string2)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                        strC = cVar.c();
                                                        strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                        String strD111110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                        if (Intrinsics.e(strC, strH)) {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD111111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD111112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD111113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD111114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD111115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD111116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD111117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                strC = cVar.c();
                                                strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                String strD111118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                if (Intrinsics.e(strC, strH)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD111119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD1111110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD1111111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        }
                                    } else if ((cVar.f() & PathComponent$MatchBitmaskType.TEXT.getValue()) > 0) {
                                        strH2 = cVar.h();
                                        strJ = com.facebook.appevents.codeless.internal.e.j(view);
                                        String strD21 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strJ));
                                        if (Intrinsics.e(strH2, strJ)) {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                                strB = cVar.b();
                                                if (view.getContentDescription() == null) {
                                                    string2 = "";
                                                } else {
                                                    string2 = view.getContentDescription().toString();
                                                }
                                                String strD111120 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                                if (Intrinsics.e(strB, string2)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                        strC = cVar.c();
                                                        strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                        String strD1111112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                        if (Intrinsics.e(strC, strH)) {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD1111113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD1111114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD1111115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD1111116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD1111117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD1111118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD1111119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                strC = cVar.c();
                                                strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                String strD11111110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                if (Intrinsics.e(strC, strH)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD11111111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD11111112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD11111113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        } else {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                                strB = cVar.b();
                                                if (view.getContentDescription() == null) {
                                                    string2 = "";
                                                } else {
                                                    string2 = view.getContentDescription().toString();
                                                }
                                                String strD111121 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                                if (Intrinsics.e(strB, string2)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                        strC = cVar.c();
                                                        strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                        String strD11111114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                        if (Intrinsics.e(strC, strH)) {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD11111115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        } else {
                                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                                strG = cVar.g();
                                                                if (view.getTag() != null) {
                                                                }
                                                                String strD11111116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                                if (!Intrinsics.e(strG, string)) {
                                                                }
                                                            }
                                                            if (i2 == list.size() - 1) {
                                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                            }
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD11111117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD11111118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD11111119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD111111110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD111111111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                strC = cVar.c();
                                                strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                String strD111111112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                if (Intrinsics.e(strC, strH)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD111111113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD111111114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD111111115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        }
                                    } else {
                                        if ((cVar.f() & PathComponent$MatchBitmaskType.DESCRIPTION.getValue()) > 0) {
                                            strB = cVar.b();
                                            if (view.getContentDescription() == null) {
                                                string2 = "";
                                            } else {
                                                string2 = view.getContentDescription().toString();
                                            }
                                            String strD111122 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string2));
                                            if (Intrinsics.e(strB, string2)) {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                    strC = cVar.c();
                                                    strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                    String strD111111116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                    if (Intrinsics.e(strC, strH)) {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD111111117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    } else {
                                                        if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                            strG = cVar.g();
                                                            if (view.getTag() != null) {
                                                            }
                                                            String strD111111118 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                            if (!Intrinsics.e(strG, string)) {
                                                            }
                                                        }
                                                        if (i2 == list.size() - 1) {
                                                            arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                        }
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD111111119 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                                strC = cVar.c();
                                                strH = com.facebook.appevents.codeless.internal.e.h(view);
                                                String strD1111111110 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                                if (Intrinsics.e(strC, strH)) {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD1111111111 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                } else {
                                                    if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                        strG = cVar.g();
                                                        if (view.getTag() != null) {
                                                        }
                                                        String strD1111111112 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                        if (!Intrinsics.e(strG, string)) {
                                                        }
                                                    }
                                                    if (i2 == list.size() - 1) {
                                                        arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                    }
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD1111111113 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        } else if ((cVar.f() & PathComponent$MatchBitmaskType.HINT.getValue()) > 0) {
                                            strC = cVar.c();
                                            strH = com.facebook.appevents.codeless.internal.e.h(view);
                                            String strD1111111114 = com.facebook.internal.x.D(com.facebook.internal.x.F0(strH));
                                            if (Intrinsics.e(strC, strH)) {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD1111111115 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            } else {
                                                if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                    strG = cVar.g();
                                                    if (view.getTag() != null) {
                                                    }
                                                    String strD1111111116 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                    if (!Intrinsics.e(strG, string)) {
                                                    }
                                                }
                                                if (i2 == list.size() - 1) {
                                                    arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                                }
                                            }
                                        } else {
                                            if ((cVar.f() & PathComponent$MatchBitmaskType.TAG.getValue()) > 0) {
                                                strG = cVar.g();
                                                if (view.getTag() != null) {
                                                }
                                                String strD1111111117 = com.facebook.internal.x.D(com.facebook.internal.x.F0(string));
                                                if (!Intrinsics.e(strG, string)) {
                                                }
                                            }
                                            if (i2 == list.size() - 1) {
                                                arrayList.add(new com.facebook.appevents.codeless.e(view, str2));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ArrayList arrayListO2 = o((ViewGroup) view);
                int size2 = arrayListO2.size();
                while (i4 < size2) {
                    arrayList.addAll(n((View) arrayListO2.get(i4), list, i2 + 1, i4, str2));
                    i4++;
                }
            }
        }
        return arrayList;
    }

    public static ArrayList o(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public static androidx.concurrent.futures.m p(androidx.concurrent.futures.k kVar) {
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = kVar.getClass();
        try {
            Object objAttachCompleter = kVar.attachCompleter(jVar);
            if (objAttachCompleter == null) {
                return mVar;
            }
            jVar.f8880a = objAttachCompleter;
            return mVar;
        } catch (Exception e2) {
            mVar.a(e2);
            return mVar;
        }
    }

    public static final String q(JSONObject jSONObject) {
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return kotlin.text.x.t(string, "\\/", RemoteSettings.FORWARD_SLASH_STRING, false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    public static final in.swiggy.android.widget.commons.mediapolicy.h r(IFeatureFlags iFeatureFlags) {
        if (iFeatureFlags == null) {
            return new in.swiggy.android.widget.commons.mediapolicy.h(false, new in.swiggy.android.widget.commons.mediapolicy.g());
        }
        String value = iFeatureFlags.getValue("xp_gd_mobile_app_enabled");
        if (value == null) {
            value = "";
        }
        if (StringsKt.T(value)) {
            value = "true";
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        String value2 = iFeatureFlags.getValue("gd_policy_config");
        Object objB = null;
        if (value2 == null) {
            value2 = "{\"video_autoplay_im_home_inline_reels_enabled\":false,\"video_autoplay_im_pdp_enabled\":false,\"video_autoplay_oic_listing_enabled\":false,\"video_autoplay_mxn_home_enabled\":false,\"im_shimmer_optmization_enabled\":false,\"im_contextual_list_optmization_enabled\":false,\"im_crouton_optimization_enabled\":false,\"im_browsable_pdp_optimization_enabled\":false}";
        } else {
            if (StringsKt.T(value2)) {
                value2 = null;
            }
            if (value2 == null) {
                value2 = "{\"video_autoplay_im_home_inline_reels_enabled\":false,\"video_autoplay_im_pdp_enabled\":false,\"video_autoplay_oic_listing_enabled\":false,\"video_autoplay_mxn_home_enabled\":false,\"im_shimmer_optmization_enabled\":false,\"im_contextual_list_optmization_enabled\":false,\"im_crouton_optimization_enabled\":false,\"im_browsable_pdp_optimization_enabled\":false}";
            }
        }
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        if (!StringsKt.T(value2)) {
            try {
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(value2, in.swiggy.android.widget.commons.mediapolicy.g.Companion.serializer());
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
            }
        }
        in.swiggy.android.widget.commons.mediapolicy.g gVar = (in.swiggy.android.widget.commons.mediapolicy.g) objB;
        if (gVar == null) {
            gVar = new in.swiggy.android.widget.commons.mediapolicy.g();
        }
        return new in.swiggy.android.widget.commons.mediapolicy.h(zO, gVar);
    }

    public static final boolean s(Throwable th) {
        return (th instanceof IOException) && Intrinsics.e(((IOException) th).getMessage(), "Canceled");
    }

    public static final boolean t(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(str, str2);
        if (string == null) {
            return false;
        }
        String lowerCase = StringsKt.u0(string).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equalsIgnoreCase("true");
    }

    public static final d1 u(Object[] objArr) {
        objArr.getClass();
        return new d1(objArr);
    }

    public static final androidx.compose.ui.q v(androidx.compose.ui.q qVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.ui.j.a(qVar, t1.a(), new androidx.compose.foundation.e0(1, function0));
    }

    public static int w(float f2) {
        int i2 = (int) (0.5f + f2);
        if (i2 != 0) {
            return i2;
        }
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : -1;
    }

    public static void x(String str, String str2, in.swiggy.android.repositories.interfaces.a aVar) {
        String name;
        str2.getClass();
        aVar.getClass();
        if (com.facebook.appevents.j.C(Boolean.valueOf(str == null || StringsKt.T(str)))) {
            ((in.swiggy.android.repositories.saveablecontexts.f) aVar).j0(str);
            if (in.swiggy.android.analytics.newrelic.m.a()) {
                in.swiggy.android.analytics.newrelic.m.b("user_sid", String.valueOf(str));
            }
        }
        if (v.class.isAnonymousClass()) {
            name = v.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = v.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        String strG = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).G();
        StringBuilder sbW = defpackage.w.w("apiRequestUrl ", str2, " response sid ", str, " user sid ");
        sbW.append(strG);
        in.swiggy.android.commons.utils.w.e(name, sbW.toString());
    }

    public static void y(String str, String str2, in.swiggy.android.repositories.interfaces.a aVar) {
        String name;
        str2.getClass();
        aVar.getClass();
        if (com.google.android.play.core.appupdate.b.v0(str != null ? StringsKt.u0(str).toString() : null)) {
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
            if (!Intrinsics.e(str, fVar.K())) {
                if (in.swiggy.android.analytics.newrelic.m.a()) {
                    String strL0 = com.google.android.play.core.appupdate.b.L0(str);
                    String strL1 = com.google.android.play.core.appupdate.b.L0(fVar.K());
                    HashMap map = new HashMap(3);
                    if (strL1 != null) {
                        map.put("old_tid_hash", strL1);
                    }
                    if (strL0 != null) {
                        map.put("new_tid_hash", strL0);
                    }
                    map.put(PaymentConstants.URL, str2);
                    if (strL0 != null) {
                        in.swiggy.android.analytics.newrelic.m.b("user_tid", strL0);
                    }
                    NewRelic.recordCustomEvent("tid_experiment", "tid_change", map);
                }
                fVar.n0(str);
            }
        }
        if (v.class.isAnonymousClass()) {
            name = v.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = v.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        String strK = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).K();
        StringBuilder sbW = defpackage.w.w("apiRequestUrl ", str2, " response tid ", str, " user tid ");
        sbW.append(strK);
        in.swiggy.android.commons.utils.w.e(name, sbW.toString());
    }

    public static void z(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public abstract v b(Object obj);

    public void c(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public abstract void f();
}
