package in.swiggy.android.web.intentChooser;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.compose.ui.layout.t0;
import androidx.compose.ui.layout.y1;
import androidx.compose.ui.layout.z1;
import androidx.room.RoomDatabase$JournalMode;
import com.bumptech.glide.manager.n;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.ts.a0;
import com.google.android.exoplayer2.extractor.ts.b0;
import com.google.android.exoplayer2.extractor.ts.d0;
import com.google.android.exoplayer2.extractor.ts.z;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.measurement.internal.e2;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.w;
import com.google.android.gms.measurement.internal.x1;
import com.google.android.gms.measurement.internal.zznk;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.play.integrity.internal.h;
import com.google.android.play.integrity.internal.i;
import com.google.common.util.concurrent.g;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s5;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.android.web.k;
import in.swiggy.android.widget.instamart.item.component.shoppingList.MultiCategoryShoppingListItemComponent;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.s;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.componentkit.basecrouton.models.f0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.u;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.v;
import org.json.JSONArray;
import rx.j;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.camera.core.impl.utils.futures.c, y1, androidx.sqlite.b, z, com.google.android.exoplayer2.text.f, g, i, com.swiggy.android.dw.schema.mutator.a, com.google.android.gms.maps.a, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.imageloading.b, in.swiggy.android.dls.imageloading.f, u, v, rx.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f68552d = new w(25);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f68553e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68554a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f68555c;

    public a(Context context, int i2) {
        this.f68554a = i2;
        switch (i2) {
            case 14:
                context.getClass();
                this.b = context;
                this.f68555c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 15));
                break;
            default:
                SharedPreferences sharedPreferences = context.getSharedPreferences("PAYU_CRASHLYTICS_APP_PREF", 0);
                this.b = sharedPreferences;
                this.f68555c = sharedPreferences != null ? sharedPreferences.edit() : null;
                break;
        }
    }

    public static in.swiggy.dls.do_component_kit.offerwidget.model.a q(t tVar) {
        s sVar = tVar.f79687e;
        DoTextInfoV2 doTextInfoV2 = sVar.f79683a;
        String str = doTextInfoV2.f79601a;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        return new in.swiggy.dls.do_component_kit.offerwidget.model.a(str, doTextInfoV2.b, doTextInfoV2.f79602c, sVar.b);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f68554a) {
            case 23:
                break;
            default:
                Integer num = ((f0) this.b).f80024e;
                if (num != null) {
                    ((ShapeableImageView) this.f68555c).setImageResource(num.intValue());
                }
                break;
        }
    }

    @Override // com.google.android.play.integrity.internal.k
    public Object a() {
        return new com.google.android.play.core.integrity.t(((n) this.b).f15511a, (com.google.android.play.integrity.internal.t) ((h) this.f68555c).a(), new com.google.android.gms.measurement.internal.v(17));
    }

    @Override // androidx.compose.ui.layout.y1
    public z1 apply() {
        return ((t0) this.b).f(this.f68555c);
    }

    @Override // androidx.compose.ui.layout.y1
    public boolean b() {
        return true;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        b2 b2Var = (b2) this.b;
        if (((Boolean) ((Function0) b2Var.f20071m).invoke()).booleanValue()) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) b2Var.f20064f;
            String str = b2Var.f20060a;
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) b2Var.f20061c).getClass();
            ((in.swiggy.android.analytics.interfaces.a) b2Var.f20064f).d(aVar.s(str, "click-microphone-permission-card-settings", "allow", 9999, in.swiggy.android.searchutils.c.k(null, null), b2Var.a()));
            com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) this.f68555c;
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            Activity activity = (Activity) fVar.b;
            intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, activity.getApplicationContext().getPackageName(), null));
            activity.startActivity(intent);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void d(com.bumptech.glide.util.a aVar) {
        b0 b0Var = (b0) this.f68555c;
        SparseArray sparseArray = b0Var.f17559f;
        x xVar = (x) this.b;
        if (aVar.q() == 0 && (aVar.q() & 128) != 0) {
            aVar.B(6);
            int iA = aVar.a() / 4;
            for (int i2 = 0; i2 < iA; i2++) {
                aVar.c(0, xVar.f17811d, 4);
                xVar.o(0);
                int i3 = xVar.i(16);
                xVar.r(3);
                if (i3 == 0) {
                    xVar.r(13);
                } else {
                    int i4 = xVar.i(13);
                    if (sparseArray.get(i4) == null) {
                        sparseArray.put(i4, new a0(new androidx.camera.camera2.internal.concurrent.a(b0Var, i4)));
                        b0Var.f17565l++;
                    }
                }
            }
            if (b0Var.f17555a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        b2 b2Var = (b2) this.b;
        if (((Boolean) ((Function0) b2Var.f20071m).invoke()).booleanValue()) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) b2Var.f20064f;
            String str = b2Var.f20060a;
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) b2Var.f20061c).getClass();
            ((in.swiggy.android.analytics.interfaces.a) b2Var.f20064f).d(aVar.s(str, "click-microphone-permission-card-settings", "deny", 9999, in.swiggy.android.searchutils.c.k(null, null), b2Var.a()));
        }
    }

    public boolean equals(Object obj) {
        switch (this.f68554a) {
            case 5:
                if (!(obj instanceof androidx.core.util.b)) {
                    return false;
                }
                androidx.core.util.b bVar = (androidx.core.util.b) obj;
                Object obj2 = bVar.f9858a;
                String str = (String) this.b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                Object obj3 = bVar.b;
                String str2 = (String) this.f68555c;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    @Override // rx.b
    public void f(j jVar) {
        rx.h hVarA = ((rx.i) this.b).a();
        jVar.f91066a.c(hVarA);
        hVarA.c(new rx.internal.operators.i(this, jVar, hVarA));
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        int i2;
        ArrayList arrayList = (ArrayList) this.f68555c;
        Long lValueOf = Long.valueOf(j2);
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
        if (iBinarySearch < 0) {
            i2 = ~iBinarySearch;
        } else {
            int size = arrayList.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (((Comparable) arrayList.get(iBinarySearch)).compareTo(lValueOf) == 0);
            i2 = iBinarySearch;
        }
        if (i2 < arrayList.size()) {
            return i2;
        }
        return -1;
    }

    @Override // com.google.android.gms.maps.a
    public void h() {
        ((Function0) this.b).invoke();
    }

    public int hashCode() {
        switch (this.f68554a) {
            case 5:
                String str = (String) this.b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = (String) this.f68555c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // org.bouncycastle.math.ec.v
    public org.bouncycastle.math.ec.w i(org.bouncycastle.math.ec.w wVar) {
        org.bouncycastle.math.ec.endo.b bVar = (org.bouncycastle.math.ec.endo.b) this.b;
        org.bouncycastle.math.ec.endo.a aVar = wVar instanceof org.bouncycastle.math.ec.endo.a ? (org.bouncycastle.math.ec.endo.a) wVar : null;
        if (aVar != null && aVar.f89724a == bVar && aVar.b != null) {
            return aVar;
        }
        q qVarR = ((q) this.f68555c).r((m) bVar.b.b);
        org.bouncycastle.math.ec.endo.a aVar2 = new org.bouncycastle.math.ec.endo.a();
        aVar2.f89724a = bVar;
        aVar2.b = qVarR;
        return aVar2;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f68554a) {
            case 23:
                in.swiggy.android.widget.instamart.item.component.shoppingList.b bVar = (in.swiggy.android.widget.instamart.item.component.shoppingList.b) this.b;
                MultiCategoryShoppingListItemComponent multiCategoryShoppingListItemComponent = (MultiCategoryShoppingListItemComponent) this.f68555c;
                in.swiggy.android.widget_instamart_item.databinding.x xVar = multiCategoryShoppingListItemComponent.f74055a;
                if (bVar == null) {
                    int i2 = MultiCategoryShoppingListItemComponent.f74054f;
                    multiCategoryShoppingListItemComponent.l();
                    xVar.f79243c.setAlpha(1.0f);
                } else {
                    in.swiggy.android.widget.instamart.item.component.shoppingList.g gVar = multiCategoryShoppingListItemComponent.b;
                    if (!Intrinsics.e(gVar != null ? Boolean.valueOf(gVar.f74090m) : null, Boolean.TRUE)) {
                        multiCategoryShoppingListItemComponent.l();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        valueAnimatorOfFloat.setDuration(2500L);
                        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(multiCategoryShoppingListItemComponent, 2));
                        valueAnimatorOfFloat.start();
                        multiCategoryShoppingListItemComponent.f74056c = valueAnimatorOfFloat;
                    } else {
                        xVar.f79243c.setAlpha(1.0f);
                    }
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        int iD = com.google.android.exoplayer2.util.x.d((ArrayList) this.f68555c, Long.valueOf(j2), false);
        return iD == -1 ? Collections.EMPTY_LIST : (List) ((ArrayList) this.b).get(iD);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[Catch: all -> 0x00b7, TRY_ENTER, TryCatch #3 {all -> 0x00b7, blocks: (B:60:0x00b6, B:63:0x00b9, B:64:0x00d1), top: B:72:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[Catch: all -> 0x00b7, TryCatch #3 {all -> 0x00b7, blocks: (B:60:0x00b6, B:63:0x00b9, B:64:0x00d1), top: B:72:0x00b4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x00b9, please report this as an issue */
    @Override // androidx.sqlite.b
    public androidx.sqlite.a l(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        androidx.room.s sVar = (androidx.room.s) this.f68555c;
        if (!str.equals(":memory:")) {
            str = sVar.f11840c.f11680a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        androidx.room.concurrent.a aVar = new androidx.room.concurrent.a(str, (sVar.f11839a || sVar.b || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = aVar.f11694a;
        reentrantLock.lock();
        b bVar = aVar.b;
        if (bVar != null) {
            try {
                bVar.u();
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    if (z) {
                        throw th;
                    }
                    throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }
        try {
            try {
                if (sVar.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                androidx.sqlite.a aVarL = ((androidx.sqlite.b) this.b).l(str);
                if (sVar.f11839a) {
                    if (sVar.f11840c.f11685g == RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING) {
                        in.swiggy.android.network.interceptors.v.k(aVarL, "PRAGMA synchronous = NORMAL");
                    } else {
                        in.swiggy.android.network.interceptors.v.k(aVarL, "PRAGMA synchronous = FULL");
                    }
                    androidx.room.s.b(aVarL);
                    sVar.f11841d.t(aVarL);
                } else {
                    try {
                        sVar.b = true;
                        androidx.room.s.a(sVar, aVarL);
                        sVar.b = false;
                    } catch (Throwable th3) {
                        sVar.b = false;
                        throw th3;
                    }
                }
                if (bVar != null && (fileChannel2 = (FileChannel) bVar.f68557c) != null) {
                    try {
                        fileChannel2.close();
                        bVar.f68557c = null;
                    } catch (Throwable th4) {
                        bVar.f68557c = null;
                        throw th4;
                    }
                }
                reentrantLock.unlock();
                return aVarL;
            } catch (Throwable th5) {
                th = th5;
                if (z) {
                    throw th;
                }
                throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
            }
        } catch (Throwable th6) {
            if (bVar != null && (fileChannel = (FileChannel) bVar.f68557c) != null) {
                try {
                    fileChannel.close();
                } finally {
                    bVar.f68557c = null;
                }
            }
            throw th6;
        }
    }

    @Override // androidx.compose.ui.layout.y1
    public boolean m(androidx.camera.camera2.interop.d dVar) {
        return true;
    }

    public JSONArray n() {
        JSONArray jSONArray;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        String string;
        String str = "";
        synchronized (this) {
            jSONArray = new JSONArray();
            try {
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                if (sharedPreferences != null && (string = sharedPreferences.getString("KEY_PAYU_LOGS", "")) != null) {
                    str = string;
                }
            } catch (Exception unused) {
                SharedPreferences sharedPreferences2 = (SharedPreferences) this.b;
                if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorClear = editorEdit.clear()) != null) {
                    editorClear.apply();
                }
            }
            if (str.length() > 0) {
                try {
                    jSONArray = new JSONArray(str);
                } catch (Exception unused2) {
                    return null;
                }
            }
            SharedPreferences.Editor editor = (SharedPreferences.Editor) this.f68555c;
            if (editor != null) {
                editor.putString("KEY_PAYU_LOGS", "");
            }
            SharedPreferences.Editor editor2 = (SharedPreferences.Editor) this.f68555c;
            if (editor2 != null) {
                editor2.commit();
            }
        }
        return jSONArray;
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        ArrayList arrayList = (ArrayList) this.f68555c;
        com.google.android.exoplayer2.util.c.e(i2 >= 0);
        com.google.android.exoplayer2.util.c.e(i2 < arrayList.size());
        return ((Long) arrayList.get(i2)).longValue();
    }

    @Override // com.google.android.gms.maps.a
    public void onCancel() {
        ((Function0) this.f68555c).invoke();
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        try {
            ((io.reactivex.functions.b) ((io.reactivex.internal.operators.single.a) this.f68555c).f86760c).accept(th);
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            th = new CompositeException(th, th2);
        }
        ((u) this.b).onError(th);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        int i2;
        switch (this.f68554a) {
            case 2:
                ((androidx.concurrent.futures.j) this.b).d(th);
                break;
            default:
                zznk zznkVar = (zznk) this.b;
                x1 x1Var = (x1) this.f68555c;
                x1Var.v();
                int i3 = 0;
                x1Var.f21713j = false;
                f1 f1Var = (f1) x1Var.b;
                if (!f1Var.f21416g.I(null, com.google.android.gms.measurement.internal.t.L0)) {
                    x1Var.X();
                    x1Var.zzj().f21443g.c("registerTriggerAsync failed with throwable", th);
                    break;
                } else {
                    if (f1Var.f21416g.I(null, com.google.android.gms.measurement.internal.t.J0)) {
                        String message = th.getMessage();
                        x1Var.n = false;
                        if (message == null) {
                            i2 = 2;
                        } else if ((th instanceof IllegalStateException) || message.contains("garbage collected") || th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                            if (message.contains("Background")) {
                                x1Var.n = true;
                            }
                            i2 = 1;
                        } else if (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) {
                            i2 = 2;
                        } else {
                            i2 = 3;
                        }
                    } else {
                        i2 = 2;
                    }
                    int i4 = i2 - 1;
                    if (i4 == 0) {
                        x1Var.zzj().f21446j.a(h0.z(f1Var.j().C()), "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", h0.z(th.toString()));
                        x1Var.f21714k = 1;
                        x1Var.S().add(zznkVar);
                        break;
                    } else if (i4 == 1) {
                        x1Var.S().add(zznkVar);
                        if (x1Var.f21714k <= 32) {
                            x1Var.zzj().f21446j.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", h0.z(f1Var.j().C()), h0.z(String.valueOf(x1Var.f21714k)), h0.z(th.toString()));
                            int i5 = x1Var.f21714k;
                            if (x1Var.f21715l == null) {
                                x1Var.f21715l = new e2(x1Var, f1Var, i3);
                            }
                            x1Var.f21715l.b(i5 * 1000);
                            x1Var.f21714k <<= 1;
                        } else {
                            x1Var.f21714k = 1;
                            x1Var.zzj().f21446j.a(h0.z(f1Var.j().C()), "registerTriggerAsync failed. May try later. App ID, throwable", h0.z(th.toString()));
                        }
                        break;
                    } else if (i4 == 2) {
                        x1Var.zzj().f21443g.a(h0.z(f1Var.j().C()), "registerTriggerAsync failed. Dropping URI. App ID, Throwable", th);
                        SparseArray sparseArrayF = x1Var.t().F();
                        sparseArrayF.put(zznkVar.f21751c, Long.valueOf(zznkVar.b));
                        x1Var.t().z(sparseArrayF);
                        x1Var.f21714k = 1;
                        x1Var.X();
                        break;
                    }
                }
                break;
        }
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        ((u) this.b).onSubscribe(bVar);
    }

    @Override // com.google.common.util.concurrent.g
    public void onSuccess() {
        zznk zznkVar = (zznk) this.b;
        String str = zznkVar.f21750a;
        x1 x1Var = (x1) this.f68555c;
        x1Var.v();
        if (!((f1) x1Var.b).f21416g.I(null, com.google.android.gms.measurement.internal.t.L0)) {
            x1Var.f21713j = false;
            x1Var.X();
            x1Var.zzj().n.c("registerTriggerAsync ran. uri", str);
            return;
        }
        SparseArray sparseArrayF = x1Var.t().F();
        sparseArrayF.put(zznkVar.f21751c, Long.valueOf(zznkVar.b));
        x1Var.t().z(sparseArrayF);
        x1Var.f21713j = false;
        x1Var.f21714k = 1;
        x1Var.zzj().n.c("Successfully registered trigger URI", str);
        x1Var.X();
    }

    public com.google.android.datatransport.cct.internal.q p() {
        return new com.google.android.datatransport.cct.internal.q((byte[]) this.b, (byte[]) this.f68555c);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        if (((in.swiggy.android.track.v4.viewmodels.openboxdelivery.c) this.b).w) {
            return;
        }
        ((Function1) this.f68555c).invoke(drawable);
    }

    public String toString() {
        switch (this.f68554a) {
            case 5:
                StringBuilder sb = new StringBuilder("Pair{");
                sb.append(this.b);
                sb.append(" ");
                sb.append(this.f68555c);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        s5 r5Var;
        w0 w0Var = (w0) this.b;
        w0 w0Var2 = (w0) this.f68555c;
        if (w0Var2 == null) {
            return w0Var;
        }
        w0 w0Var3 = new w0(w0Var2.b, (k1) null, (r5) null, (b3) null, 30);
        k1 k1VarU = in.swiggy.android.widget.multisizemxn.item.n.u(w0Var.f26121c, w0Var2.f26121c, w0Var3.f26121c);
        s5 s5Var = w0Var.f26122d;
        s5 s5Var2 = w0Var2.f26122d;
        if ((s5Var instanceof r5) && (s5Var2 instanceof r5)) {
            r5 r5Var2 = (r5) s5Var;
            r5 r5Var3 = (r5) s5Var2;
            String str = (String) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(r5Var2.b, r5Var3.b, "");
            Map map = (Map) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(r5Var2.f26248c, r5Var3.f26248c, null);
            str.getClass();
            r5Var = new r5(str, map);
        } else {
            r5Var = (s5) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(s5Var, s5Var2, w0Var3.f26122d);
        }
        return w0.c(w0Var, null, k1VarU, r5Var, (c3) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(w0Var.f26124f, w0Var2.f26124f, w0Var3.f26124f), 9);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return ((ArrayList) this.f68555c).size();
    }

    public void x(byte[] bArr) {
        this.b = bArr;
    }

    public void y(byte[] bArr) {
        this.f68555c = bArr;
    }

    private final void r() {
    }

    private final void t() {
    }

    @Override // androidx.compose.ui.layout.y1
    public void cancel() {
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void a(com.google.android.exoplayer2.util.w wVar, l lVar, d0 d0Var) {
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f68554a = i2;
        this.b = obj;
        this.f68555c = obj2;
    }

    public a(n nVar, h hVar, com.moengage.pushbase.a aVar) {
        this.f68554a = 10;
        this.b = nVar;
        this.f68555c = hVar;
    }

    public /* synthetic */ a(Object obj, Object obj2, boolean z, int i2) {
        this.f68554a = i2;
        this.b = obj2;
        this.f68555c = obj;
    }

    public /* synthetic */ a(int i2) {
        this.f68554a = i2;
    }

    public a(androidx.compose.runtime.internal.b bVar, p pVar) {
        this.f68554a = 16;
        bVar.getClass();
        pVar.getClass();
        this.b = bVar;
        this.f68555c = pVar;
    }

    public a(CustomIntentChooserBottomSheetFragment customIntentChooserBottomSheetFragment, k kVar) {
        this.f68554a = 0;
        kVar.getClass();
        this.b = customIntentChooserBottomSheetFragment;
        this.f68555c = kVar;
    }

    public a(w0 w0Var, w0 w0Var2) {
        this.f68554a = 13;
        w0Var.getClass();
        this.b = w0Var;
        this.f68555c = w0Var2;
    }

    public a(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar) {
        this.f68554a = 18;
        aVar.getClass();
        this.b = aVar;
        this.f68555c = bVar;
    }

    public a(in.swiggy.android.analytics.interfaces.a aVar, BusinessLine businessLine) {
        Map mapC;
        this.f68554a = 20;
        businessLine.getClass();
        this.b = aVar;
        if (businessLine == BusinessLine.Instamart) {
            mapC = androidx.compose.ui.unit.a.q("bl", "IM");
        } else {
            mapC = p0.c();
        }
        this.f68555c = mapC;
    }

    public a(in.swiggy.android.analytics.gtm.b bVar, in.swiggy.koordinates.compass.core.b bVar2, in.swiggy.android.repositories.interfaces.a aVar) {
        this.f68554a = 15;
        bVar2.getClass();
        aVar.getClass();
        this.b = bVar2;
        this.f68555c = aVar;
    }

    public a(in.swiggy.android.mndutils.n nVar) {
        this.f68554a = 11;
        this.f68555c = (String) nVar.f57224c;
        this.b = (com.google.android.exoplayer2.text.cea.i) nVar.b;
    }

    public a(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar) {
        this.f68554a = 22;
        kVar.getClass();
        dVar.getClass();
        this.b = kVar;
        this.f68555c = dVar;
    }

    public a(String str) {
        this.f68554a = 1;
        this.b = (ExtraSupportedOutputSizeQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ExtraSupportedOutputSizeQuirk.class);
        this.f68555c = new androidx.camera.camera2.internal.compat.workaround.b(str, 0, false);
    }

    public a(androidx.room.s sVar, androidx.sqlite.b bVar) {
        this.f68554a = 4;
        bVar.getClass();
        this.f68555c = sVar;
        this.b = bVar;
    }

    public a(b0 b0Var) {
        this.f68554a = 7;
        this.f68555c = b0Var;
        this.b = new x(new byte[4], 4);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f68554a) {
            case 2:
                ((androidx.concurrent.futures.j) this.b).b((androidx.camera.core.s) this.f68555c);
                break;
            default:
                ((u) this.b).onSuccess(obj);
                break;
        }
    }
}
