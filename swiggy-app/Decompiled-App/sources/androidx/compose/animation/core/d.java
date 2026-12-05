package androidx.compose.animation.core;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.fragment.app.Fragment;
import com.moengage.core.model.AppStatus;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonDecodingException;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.chromium.net.ExperimentalCronetEngine;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2501a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2502c;

    public /* synthetic */ d(androidx.compose.ui.graphics.layer.a aVar, String str, Object obj) {
        this.f2501a = 6;
        this.b = str;
        this.f2502c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x037f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0381 A[LOOP:5: B:117:0x034f->B:127:0x0381, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x0384 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String[] strArrNames;
        int i2 = this.f2501a;
        int i3 = 8;
        boolean zHasSystemFeature = false;
        zHasSystemFeature = false;
        zHasSystemFeature = false;
        zHasSystemFeature = false;
        zHasSystemFeature = false;
        zHasSystemFeature = false;
        Object obj = this.f2502c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((kotlinx.coroutines.channels.e) obj2).g(obj);
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.q qVar = (androidx.compose.foundation.q) obj2;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                qVar.w = qVar.r.a(h0Var.f7814a.h(), h0Var.getLayoutDirection(), h0Var);
                return Unit.f87273a;
            case 2:
                ((Ref$ObjectRef) obj2).f87429a = androidx.compose.ui.node.c0.a((androidx.compose.foundation.s0) obj, androidx.compose.ui.layout.r1.f7694a);
                return Unit.f87273a;
            case 3:
                androidx.compose.runtime.a2 a2Var = (androidx.compose.runtime.a2) obj;
                if (((AtomicInt) ((com.facebook.applinks.c) obj2).b).get() == 0) {
                    a2Var.invoke();
                }
                return Unit.f87273a;
            case 4:
                androidx.collection.q0 q0Var = (androidx.collection.q0) obj2;
                androidx.compose.runtime.s sVar = (androidx.compose.runtime.s) obj;
                Object[] objArr = q0Var.b;
                long[] jArr = q0Var.f2188a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j2 = jArr[i4];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((255 & j2) < 128) {
                                    sVar.A(objArr[(i4 << 3) + i6]);
                                }
                                j2 >>= 8;
                            }
                            if (i5 == 8) {
                                if (i4 != length) {
                                    i4++;
                                }
                            }
                        } else if (i4 != length) {
                            i4++;
                        }
                    }
                }
                return Unit.f87273a;
            case 5:
                androidx.navigation.o oVar = (androidx.navigation.o) obj2;
                Fragment fragment = (Fragment) obj;
                for (androidx.navigation.l lVar : (Iterable) oVar.f11063f.f87960a.getValue()) {
                    if (androidx.navigation.fragment.g.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + lVar + " due to fragment " + fragment + " viewmodel being cleared");
                    }
                    oVar.c(lVar);
                }
                return Unit.f87273a;
            case 6:
                return "Core_Properties processObjectAttribute() : Will process: " + ((String) obj2) + " : " + obj;
            case 7:
                ((com.moengage.core.internal.f) obj2).a((Context) obj);
                return Unit.f87273a;
            case 8:
                StringBuilder sb = new StringBuilder("Core_DataTrackingHandler trackInstallOrUpdate() : Status: ");
                ((androidx.work.impl.model.j) obj2).getClass();
                sb.append((AppStatus) obj);
                return sb.toString();
            case 9:
                StringBuilder sb2 = new StringBuilder("Core_DeviceAttributeHandler trackDeviceAttribute() : Attribute: ");
                ((com.moengage.core.internal.b) obj2).getClass();
                sb2.append((com.moengage.core.internal.model.d) obj);
                sb2.append(", shouldIgnore cached value: false");
                return sb2.toString();
            case 10:
                com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) obj2;
                com.moengage.core.internal.initialisation.i iVar = (com.moengage.core.internal.initialisation.i) obj;
                try {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.initialisation.g(iVar, 9), 7);
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVar = com.moengage.core.internal.global.a.f24112a;
                    String str = tVar.f24462a.f24344a;
                    str.getClass();
                    if (com.moengage.core.internal.global.a.f24113c.get(str) != null) {
                        throw new ClassCastException();
                    }
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(iVar, i3), 4);
                }
                return Unit.f87273a;
            case 11:
                return ((String) ((androidx.compose.ui.node.c1) obj2).f7783g) + " addOrUpdateDeviceAttribute() : " + ((androidx.compose.foundation.text.input.internal.n) obj);
            case 12:
                return ((String) ((androidx.compose.ui.node.c1) obj2).f7783g) + " writeBatch() : Batch-id: " + ((com.moengage.core.internal.model.database.entity.b) obj).f24316a;
            case 13:
                ((in.swiggy.android.analytics.newrelic.l) obj2).q("swiggy_startup_metrics", null, (Map) obj);
                return Unit.f87273a;
            case 14:
                Context context = (Context) obj2;
                in.swiggy.android.commons.utils.j jVar = (in.swiggy.android.commons.utils.j) obj;
                int i7 = Build.VERSION.SDK_INT;
                String string = jVar.f32002a.getString("android_window_resolution_variant", (i7 >= 30 ? Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle")) : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).toString());
                if (string != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != 3569038) {
                        if (iHashCode == 97196323) {
                            string.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        } else if (iHashCode == 521872682 && string.equals("fold_only") && i7 >= 30) {
                            zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle");
                        }
                    } else if (string.equals("true")) {
                        zHasSystemFeature = true;
                    }
                }
                return Boolean.valueOf(zHasSystemFeature);
            case 15:
                ((in.swiggy.android.feature.landing.viewmodel.k0) obj2).M(in.swiggy.android.feature.landing.viewmodel.k0.B((List) obj));
                return Unit.f87273a;
            case 16:
                Context context2 = (Context) obj2;
                in.swiggy.android.network.cronet.c cVar = (in.swiggy.android.network.cronet.c) obj;
                ExperimentalCronetEngine.Builder builder = new ExperimentalCronetEngine.Builder(context2);
                in.swiggy.android.tejas.network.retrofit.utils.d dVar = cVar.b;
                builder.enableBrotli(dVar.j());
                builder.enableQuic(dVar.k());
                File file = new File(context2.getCacheDir(), "cronet_cache");
                file.mkdirs();
                builder.setStoragePath(file.getAbsolutePath());
                builder.enableHttpCache(3, 2097152L);
                builder.addQuicHint("disc.swiggy.com", 443, 443);
                builder.addQuicHint("media-assets.swiggy.com", 443, 443);
                ExperimentalCronetEngine experimentalCronetEngineBuild = builder.build();
                Object f87262a = cVar.f60202c.getF87262a();
                f87262a.getClass();
                experimentalCronetEngineBuild.addRequestFinishedListener(new in.swiggy.android.network.cronet.b((Executor) f87262a, cVar.f60201a));
                return experimentalCronetEngineBuild;
            case 17:
                return ((in.swiggy.android.mvvm.services.k) obj2).f(((in.swiggy.android.nux.loginsignup.phonenumber.k) obj).p1);
            case 18:
                kotlin.text.o oVar2 = Regex.b;
                return ((Regex) obj2).b((CharSequence) obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return com.facebook.internal.x.v((String) obj2, kotlinx.serialization.descriptors.d.b, new SerialDescriptor[0], new kotlinx.serialization.e((kotlinx.serialization.f) obj, zHasSystemFeature ? 1 : 0));
            case 20:
                kotlinx.serialization.internal.b0 b0Var = (kotlinx.serialization.internal.b0) obj2;
                String str2 = (String) obj;
                kotlinx.serialization.internal.a0 a0Var = (kotlinx.serialization.internal.a0) b0Var.f88509d;
                if (a0Var == null) {
                    Enum[] enumArr = (Enum[]) b0Var.f88508c;
                    a0Var = new kotlinx.serialization.internal.a0(str2, enumArr.length);
                    for (Enum r0 : enumArr) {
                        a0Var.k(r0.name(), false);
                    }
                }
                return a0Var;
            case 21:
                return com.facebook.internal.x.v((String) obj2, kotlinx.serialization.descriptors.j.f88495e, new SerialDescriptor[0], new kotlinx.serialization.internal.g1((kotlinx.serialization.internal.b0) obj, zHasSystemFeature ? 1 : 0));
            case 22:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj2;
                kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kotlinx.serialization.json.i iVar2 = bVar.f88605a;
                kotlinx.serialization.json.internal.k.i(serialDescriptor, bVar);
                int iE = serialDescriptor.e();
                for (int i8 = 0; i8 < iE; i8++) {
                    List listG = serialDescriptor.g(i8);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listG) {
                        if (obj3 instanceof kotlinx.serialization.json.v) {
                            arrayList.add(obj3);
                        }
                    }
                    kotlinx.serialization.json.v vVar = (kotlinx.serialization.json.v) CollectionsKt.p0(arrayList);
                    if (vVar != null && (strArrNames = vVar.names()) != null) {
                        for (String str3 : strArrNames) {
                            String str4 = Intrinsics.e(serialDescriptor.d(), kotlinx.serialization.descriptors.i.b) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str3)) {
                                throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "The suggested name '" + str3 + "' for " + str4 + SafeJsonPrimitive.NULL_CHAR + serialDescriptor.f(i8) + " is already one of the names for " + str4 + SafeJsonPrimitive.NULL_CHAR + serialDescriptor.f(((Number) kotlin.collections.p0.d(linkedHashMap, str3)).intValue()) + " in " + serialDescriptor, null, null, null));
                            }
                            linkedHashMap.put(str3, Integer.valueOf(i8));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? kotlin.collections.p0.c() : linkedHashMap;
            case 23:
                return Http2Connection.ReaderRunnable.headers$lambda$0$0((Http2Connection) obj2, (Http2Stream) obj);
            default:
                return Http2Connection.ReaderRunnable.applyAndAckSettings$lambda$0$0$1((Http2Connection) obj2, (Ref$ObjectRef) obj);
        }
    }

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f2501a = i2;
        this.b = obj;
        this.f2502c = obj2;
    }

    public /* synthetic */ d(androidx.navigation.l lVar, androidx.navigation.o oVar, androidx.navigation.fragment.g gVar, Fragment fragment) {
        this.f2501a = 5;
        this.b = oVar;
        this.f2502c = fragment;
    }
}
