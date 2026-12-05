package androidx.compose.foundation.lazy.layout;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.opengl.Matrix;
import android.os.Bundle;
import androidx.compose.ui.layout.a2;
import androidx.databinding.ObservableField;
import androidx.lifecycle.SavedStateHandle;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 implements in.swiggy.android.dls.imageloading.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4068a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4071e;

    public r1(SavedStateHandle savedStateHandle) {
        this.f4068a = 7;
        savedStateHandle.getClass();
        this.f4069c = savedStateHandle;
        this.f4070d = new LinkedHashMap();
        this.f4071e = new LinkedHashMap();
        Bundle bundle = (Bundle) savedStateHandle.get("compose_navigation_pending_request_owners");
        if (bundle == null) {
            return;
        }
        Set<String> setKeySet = bundle.keySet();
        setKeySet.getClass();
        for (String str : setKeySet) {
            String string = bundle.getString(str);
            if (string != null) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f4070d;
                Object cVar = linkedHashMap.get(string);
                if (cVar == null) {
                    cVar = new in.swiggy.android.compose.navigation.c();
                    linkedHashMap.put(string, cVar);
                }
                in.swiggy.android.compose.navigation.c cVar2 = (in.swiggy.android.compose.navigation.c) cVar;
                if (cVar2.b != null) {
                    androidx.work.impl.model.p.g(defpackage.w.D("Saved navigation entry ", string, " has more than one unresolved request"));
                    throw null;
                }
                ((LinkedHashMap) this.f4071e).put(str, string);
                cVar2.b = str;
            }
        }
    }

    public static /* synthetic */ com.bumptech.glide.disklrucache.c c(r1 r1Var) {
        return (com.bumptech.glide.disklrucache.c) r1Var.f4069c;
    }

    public static /* synthetic */ boolean[] d(r1 r1Var) {
        return (boolean[]) r1Var.f4070d;
    }

    public static void j(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f2 = fArr2[10];
        float f3 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
        float f4 = fArr2[10] / fSqrt;
        fArr[0] = f4;
        float f5 = fArr2[8];
        fArr[2] = f5 / fSqrt;
        fArr[8] = (-f5) / fSqrt;
        fArr[10] = f4;
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        str.getClass();
        in.swiggy.android.widget.rig.compose.factory.f0 f0Var = (in.swiggy.android.widget.rig.compose.factory.f0) this.f4069c;
        Context applicationContext = f0Var.f77494e.b.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(applicationContext).f(applicationContext);
        eVar.getClass();
        SharedPreferences sharedPreferences = f0Var.b;
        sharedPreferences.getClass();
        boolean z = true;
        if (com.facebook.appevents.j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true) && !this.b) {
            z = false;
        }
        com.bumptech.glide.request.a aVarZ = eVar.l();
        Integer num = (Integer) this.f4070d;
        if (num != null) {
            aVarZ = aVarZ.v(num.intValue());
            aVarZ.getClass();
        }
        ((com.bumptech.glide.l) ((com.bumptech.glide.l) aVarZ).X(str).C(new com.bumptech.glide.load.engine.d((BucketKey$BucketKeyValue) this.f4071e))).K(bVar2).a(new in.swiggy.android.commonsui.glide.g(applicationContext, z)).b0();
    }

    public void a() {
        com.bumptech.glide.disklrucache.d.a((com.bumptech.glide.disklrucache.d) this.f4071e, this, false);
    }

    public void b() {
        if (this.b) {
            return;
        }
        try {
            a();
        } catch (IOException unused) {
        }
    }

    public void e(boolean z) {
        in.swiggy.android.feature.search.e0 e0Var = (in.swiggy.android.feature.search.e0) this.f4069c;
        in.swiggy.android.searchpagecommons.interfaces.a aVar = (in.swiggy.android.searchpagecommons.interfaces.a) this.f4070d;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f4071e;
        iFeatureFlags.getClass();
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_search_collapsing_toolbar"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zE = Intrinsics.e(iFeatureFlags.getValue("search_hiding_scroll"), "default");
        if (!zO || zE) {
            return;
        }
        if (z && this.b) {
            if (e0Var.R2.k2.b || e0Var.S2.o.b) {
                ((in.swiggy.android.fragmentservices.impl.l) aVar).P(false, e0Var.u3);
                this.b = false;
                return;
            }
            return;
        }
        if (z || this.b) {
            return;
        }
        if (e0Var.R2.k2.b || e0Var.S2.o.b) {
            ((in.swiggy.android.fragmentservices.impl.l) aVar).P(true, e0Var.u3);
            this.b = true;
        }
    }

    public void f() {
        com.payu.crashlogger.e.p();
        if (this.b) {
            defpackage.e.f("Navigation result bus is closed");
        }
    }

    public void g(Object obj, String str) {
        obj.getClass();
        str.getClass();
        f();
        in.swiggy.android.compose.navigation.c cVar = (in.swiggy.android.compose.navigation.c) ((LinkedHashMap) this.f4070d).get(obj);
        if (cVar != null && Intrinsics.e(cVar.b, str)) {
            ((LinkedHashMap) this.f4071e).remove(str);
            cVar.b = null;
            t();
        }
    }

    public void h() {
        com.bumptech.glide.disklrucache.d.a((com.bumptech.glide.disklrucache.d) this.f4071e, this, true);
        this.b = true;
    }

    public void i(boolean z) {
        switch (this.f4068a) {
            case 1:
                coil.disk.d dVar = (coil.disk.d) this.f4071e;
                synchronized (dVar) {
                    try {
                        if (this.b) {
                            throw new IllegalStateException("editor is closed");
                        }
                        if (Intrinsics.e(((coil.disk.a) this.f4069c).f13151g, this)) {
                            coil.disk.d.a(dVar, this, z);
                        }
                        this.b = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                coil3.disk.e eVar = (coil3.disk.e) this.f4071e;
                synchronized (eVar.f13581h) {
                    try {
                        if (this.b) {
                            throw new IllegalStateException("editor is closed");
                        }
                        if (Intrinsics.e(((coil3.disk.b) this.f4069c).f13570g, this)) {
                            coil3.disk.e.a(eVar, this, z);
                        }
                        this.b = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public okio.e0 k(int i2) {
        okio.e0 e0Var;
        okio.e0 e0Var2;
        switch (this.f4068a) {
            case 1:
                coil.disk.d dVar = (coil.disk.d) this.f4071e;
                synchronized (dVar) {
                    if (this.b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    ((boolean[]) this.f4070d)[i2] = true;
                    Object obj = ((coil.disk.a) this.f4069c).f13148d.get(i2);
                    coil.disk.c cVar = dVar.p;
                    okio.e0 e0Var3 = (okio.e0) obj;
                    if (!cVar.exists(e0Var3)) {
                        coil.util.h.a(cVar.sink(e0Var3));
                    }
                    e0Var = (okio.e0) obj;
                }
                return e0Var;
            default:
                coil3.disk.e eVar = (coil3.disk.e) this.f4071e;
                synchronized (eVar.f13581h) {
                    if (this.b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    ((boolean[]) this.f4070d)[i2] = true;
                    Object obj2 = ((coil3.disk.b) this.f4069c).f13567d.get(i2);
                    coil3.util.d.a(eVar.q, (okio.e0) obj2);
                    e0Var2 = (okio.e0) obj2;
                }
                return e0Var2;
        }
    }

    public in.swiggy.address.searchLocation.sources.data.g l(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar, ItemBackground itemBackground, int i2) {
        in.swiggy.android.dls.icon.compose.b bVar2 = new in.swiggy.android.dls.icon.compose.b(((in.swiggy.address.utils.c) ((in.swiggy.android.swiggylocation.base.a) this.f4071e)).i(AddressIconSize.size16, true).getResId());
        String strM = bVar.m();
        String str = strM == null ? "" : strM;
        String strA = bVar.getFormattedAddress();
        String str2 = strA == null ? "" : strA;
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e eVarF = bVar.getGeometry();
        Location location = null;
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g location2 = eVarF != null ? eVarF.getLocation() : null;
        if (location2 != null) {
            location = new Location("");
            location.setLatitude(location2.getLatitude());
            location.setLongitude(location2.getLongitude());
        }
        return new in.swiggy.address.searchLocation.sources.data.g(bVar, str, str2, location, i2, bVar2, itemBackground, itemBackground == ItemBackground.TOP_ROUNDED || itemBackground == ItemBackground.CENTER);
    }

    public ArrayList m() {
        LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.f4069c)).E();
        linkedListE.getClass();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(linkedListE, 10));
        int i2 = 0;
        for (Object obj : linkedListE) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) obj;
            ItemBackground itemBackgroundO = in.swiggy.android.feature.egregiouscart.d.O(i2, linkedListE.size());
            bVar.getClass();
            arrayList.add(l(bVar, itemBackgroundO, i2));
            i2 = i3;
        }
        return arrayList;
    }

    public File n() {
        File file;
        synchronized (((com.bumptech.glide.disklrucache.d) this.f4071e)) {
            try {
                com.bumptech.glide.disklrucache.c cVar = (com.bumptech.glide.disklrucache.c) this.f4069c;
                if (cVar.f14999f != this) {
                    throw new IllegalStateException();
                }
                if (!cVar.f14998e) {
                    ((boolean[]) this.f4070d)[0] = true;
                }
                file = cVar.f14997d[0];
                ((com.bumptech.glide.disklrucache.d) this.f4071e).f15001a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public void o(String str, boolean z) {
        in.swiggy.android.rx.favorite.usecase.a aVarN = ((in.swiggy.android.imshoppinglist.databinding.f) this.f4071e).n(str, z, this.b);
        ((ObservableField) this.f4069c).f(aVarN.f62957a);
        ((ObservableField) this.f4070d).f(aVarN.b);
        if (z) {
            this.b = true;
        } else if (this.b) {
            this.b = false;
        }
    }

    public in.swiggy.android.searchcommons.s p() {
        Stack stack = (Stack) this.f4070d;
        if (stack.isEmpty()) {
            return null;
        }
        return (in.swiggy.android.searchcommons.s) stack.peek();
    }

    public in.swiggy.android.searchcommons.s q() {
        Function0 function0 = (Function0) this.f4069c;
        Stack stack = (Stack) this.f4070d;
        if (stack.size() <= 1) {
            function0.invoke();
            return null;
        }
        ((in.swiggy.android.searchcommons.s) stack.pop()).k4();
        in.swiggy.android.searchcommons.s sVar = (in.swiggy.android.searchcommons.s) stack.peek();
        sVar.j4();
        function0.invoke();
        return sVar;
    }

    public boolean r(in.swiggy.android.compose.navigation.kit.b bVar) {
        in.swiggy.android.compose.navigation.c cVar;
        bVar.getClass();
        f();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f4071e;
        String str = bVar.f33848a;
        Object obj = linkedHashMap.get(str);
        if (obj == null || (cVar = (in.swiggy.android.compose.navigation.c) ((LinkedHashMap) this.f4070d).get(obj)) == null || !Intrinsics.e(cVar.b, str)) {
            return false;
        }
        linkedHashMap.remove(str);
        cVar.b = null;
        t();
        return !(cVar.f33835a.g(bVar) instanceof kotlinx.coroutines.channels.g);
    }

    public void s(in.swiggy.android.searchcommons.s sVar) {
        Stack stack = (Stack) this.f4070d;
        if (!stack.isEmpty()) {
            ((in.swiggy.android.searchcommons.s) stack.peek()).k4();
        }
        sVar.j4();
        stack.push(sVar);
        ((Function0) this.f4069c).invoke();
    }

    public void t() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : ((LinkedHashMap) this.f4071e).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            value.getClass();
            bundle.putString(str, (String) value);
        }
        ((SavedStateHandle) this.f4069c).set("compose_navigation_pending_request_owners", bundle);
    }

    public String u() {
        if (!this.b) {
            this.b = true;
            this.f4070d = ((com.google.android.gms.measurement.internal.q0) this.f4071e).E().getString((String) this.f4069c, null);
        }
        return (String) this.f4070d;
    }

    public void v(String str) {
        SharedPreferences.Editor editorEdit = ((com.google.android.gms.measurement.internal.q0) this.f4071e).E().edit();
        editorEdit.putString((String) this.f4069c, str);
        editorEdit.apply();
        this.f4070d = str;
    }

    public r1(com.google.android.gms.measurement.internal.q0 q0Var, String str) {
        this.f4068a = 5;
        this.f4071e = q0Var;
        com.google.android.gms.common.internal.c0.f(str);
        this.f4069c = str;
    }

    public r1(Function0 function0) {
        this.f4068a = 11;
        this.f4069c = function0;
        this.f4070d = new Stack();
        this.f4071e = "";
    }

    public r1(in.swiggy.android.analytics.interfaces.a aVar, boolean z) {
        this.f4068a = 9;
        aVar.getClass();
        this.f4069c = aVar;
        this.b = z;
        this.f4071e = new com.google.android.gms.measurement.internal.v(28);
    }

    public r1(in.swiggy.android.feature.search.e0 e0Var, in.swiggy.android.searchpagecommons.interfaces.a aVar, IFeatureFlags iFeatureFlags) {
        this.f4068a = 8;
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f4069c = e0Var;
        this.f4070d = aVar;
        this.f4071e = iFeatureFlags;
        this.b = true;
    }

    public r1(ObservableField observableField, ObservableField observableField2, in.swiggy.android.mvvm.services.k kVar) {
        this.f4068a = 10;
        observableField.getClass();
        observableField2.getClass();
        kVar.getClass();
        this.f4069c = observableField;
        this.f4070d = observableField2;
        this.f4071e = new in.swiggy.android.imshoppinglist.databinding.f(kVar);
    }

    public r1(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.swiggylocation.base.a aVar2, in.swiggy.koordinates.compass.core.b bVar) {
        this.f4068a = 6;
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        this.f4069c = aVar;
        this.f4070d = bVar;
        this.f4071e = aVar2;
    }

    public r1() {
        this.f4068a = 4;
        this.f4069c = new float[16];
        this.f4070d = new float[16];
        this.f4071e = new androidx.activity.result.i();
    }

    public r1(n0 n0Var, a2 a2Var, s1 s1Var) {
        this.f4068a = 0;
        this.f4069c = n0Var;
        this.f4070d = a2Var;
        this.f4071e = s1Var;
        this.b = true;
    }

    public r1(coil3.disk.e eVar, coil3.disk.b bVar) {
        this.f4068a = 2;
        this.f4071e = eVar;
        this.f4069c = bVar;
        this.f4070d = new boolean[2];
    }

    public r1(coil.disk.d dVar, coil.disk.a aVar) {
        this.f4068a = 1;
        this.f4071e = dVar;
        this.f4069c = aVar;
        this.f4070d = new boolean[2];
    }

    public r1(com.bumptech.glide.disklrucache.d dVar, com.bumptech.glide.disklrucache.c cVar) {
        this.f4068a = 3;
        this.f4071e = dVar;
        this.f4069c = cVar;
        this.f4070d = cVar.f14998e ? null : new boolean[dVar.f15006g];
    }

    public r1(in.swiggy.android.widget.rig.compose.factory.f0 f0Var, boolean z, Integer num, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        this.f4068a = 12;
        this.f4069c = f0Var;
        this.b = z;
        this.f4070d = num;
        this.f4071e = bucketKey$BucketKeyValue;
    }
}
