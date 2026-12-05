package com.mixpanel.android.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.q;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.j;
import com.moengage.richnotification.internal.builder.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.glide.e;
import in.swiggy.android.commonsui.glide.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.f;
import in.swiggy.android.commonsui.view.m;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.discovery.usecases.a1;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements in.swiggy.android.dls.imageloading.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23836a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f23837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f23838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f23839e;

    public b(q qVar) {
        qVar.getClass();
        this.f23837c = qVar;
        this.f23838d = new ArrayList();
        this.f23836a = true;
        this.f23839e = new a1(this, 0);
    }

    public static Map d(Uri uri) {
        String queryParameter;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return p0.c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : queryParameterNames) {
            if (!Intrinsics.e(str, "is_reload") && !Intrinsics.e(str, "movieBeamQRSource") && (queryParameter = uri.getQueryParameter(str)) != null && queryParameter.length() != 0) {
                if (Intrinsics.e(str, "roomNumber")) {
                    linkedHashMap.put("roomNo", queryParameter);
                }
                linkedHashMap.put(str, queryParameter);
            }
        }
        return linkedHashMap;
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        str.getClass();
        d dVar = (d) this.f23837c;
        Context applicationContext = ((i) dVar.f24786g).b.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        e eVar = (e) com.bumptech.glide.c.b(applicationContext).f(applicationContext);
        eVar.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) dVar.f24783d;
        sharedPreferences.getClass();
        boolean z = !j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true) || this.f23836a;
        androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(r.ERROR_CODE_BAD_REQUEST, true);
        com.bumptech.glide.request.a aVarZ = eVar.l();
        Integer num = (Integer) this.f23838d;
        if (num != null) {
            aVarZ = aVarZ.v(num.intValue());
            aVarZ.getClass();
        }
        l lVarL = ((l) ((l) aVarZ).W(str).C(new com.bumptech.glide.load.engine.d((BucketKey$BucketKeyValue) this.f23839e))).K(bVar2).a(new g(applicationContext, z));
        if (this.b) {
            com.bumptech.glide.load.resource.drawable.d dVar2 = new com.bumptech.glide.load.resource.drawable.d();
            dVar2.f15532a = aVar;
            lVarL = lVarL.d0(dVar2);
        }
        lVarL.b0();
    }

    public void a(String str) {
        Map map;
        if (this.b) {
            return;
        }
        if (!Intrinsics.e(((IFeatureFlags) this.f23837c).getValue("and_enable_food_refresh_with_metamap"), "true")) {
            this.f23838d = null;
            this.f23836a = false;
            return;
        }
        if (str == null || str.length() == 0) {
            this.f23838d = null;
            this.f23836a = false;
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            boolean zE = Intrinsics.e(uri.getQueryParameter("is_reload"), "true");
            this.f23836a = zE;
            if (!zE) {
                this.f23838d = null;
                return;
            }
            String queryParameter = uri.getQueryParameter("metaMap");
            if (queryParameter == null || queryParameter.length() == 0) {
                map = null;
            } else {
                String strDecode = Uri.decode(queryParameter);
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                strDecode.getClass();
                aVar.getClass();
                z1 z1Var = z1.f88597a;
                map = (Map) aVar.b(strDecode, new r0(z1Var, z1Var));
            }
            this.f23838d = map;
        } catch (Exception unused) {
            w.e("FoodDeeplinkHelper", "message");
            this.f23838d = null;
            this.f23836a = false;
        }
    }

    public void b(String str) {
        if (str == null || str.length() == 0) {
            this.b = false;
            this.f23839e = null;
            this.f23836a = false;
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            boolean zE = Intrinsics.e(uri.getQueryParameter("movieBeamQRSource"), "true");
            boolean zE2 = Intrinsics.e(uri.getQueryParameter("is_reload"), "true");
            if (zE && zE2) {
                this.f23836a = true;
            }
            if (!zE) {
                this.b = false;
                this.f23839e = null;
                this.f23836a = false;
                return;
            }
            Map mapD = d(uri);
            this.f23839e = mapD;
            String str2 = (String) mapD.get("hotelId");
            Map map = (Map) this.f23839e;
            String str3 = map != null ? (String) map.get("roomNumber") : null;
            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                this.b = true;
                return;
            }
            this.b = false;
            this.f23839e = null;
            this.f23836a = false;
        } catch (Exception unused) {
            this.b = false;
            this.f23839e = null;
            this.f23836a = false;
        }
    }

    public ArrayList c() {
        ArrayList arrayList = (ArrayList) this.f23838d;
        if (this.f23836a) {
            if (this.b) {
                arrayList.clear();
                for (in.swiggy.android.mvvm.base.a aVar : (q) this.f23837c) {
                    u uVar = aVar instanceof u ? (u) aVar : null;
                    if (uVar != null && uVar.s1().e() && !arrayList.contains(uVar)) {
                        arrayList.add(uVar);
                    }
                }
                this.f23836a = false;
            } else {
                arrayList.clear();
            }
        }
        return new ArrayList(arrayList);
    }

    public void e(View view, boolean z) {
        try {
            in.swiggy.android.commonsui.view.shimmer.a aVar = (in.swiggy.android.commonsui.view.shimmer.a) view.getLayoutParams();
            if (!z) {
                g(view);
                return;
            }
            int i2 = aVar.f32926a;
            if (z) {
                if (view.getTag(-14326) == null) {
                    view.setTag(-14326, Integer.valueOf(view.getVisibility()));
                }
                view.setVisibility(i2);
            }
        } catch (Throwable th) {
            w.l("b", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(View view, boolean z) {
        if (view.getLayoutParams() instanceof in.swiggy.android.commonsui.view.shimmer.a) {
            e(view, z);
            return;
        }
        if (view instanceof f) {
            ((f) view).setContentLoading(z);
            return;
        }
        if (!z) {
            g(view);
        } else if (view.getVisibility() == 0 && z) {
            if (view.getTag(-14326) == null) {
                view.setTag(-14326, Integer.valueOf(view.getVisibility()));
            }
            view.setVisibility(4);
        }
    }

    public void g(View view) {
        try {
            if (this.b || view.getTag(-14326) == null) {
                return;
            }
            view.setVisibility(((Integer) view.getTag(-14326)).intValue());
            view.setTag(-14326, null);
        } catch (Throwable th) {
            w.l("b", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(View view, boolean z) {
        m mVar;
        if (!(view instanceof ViewGroup)) {
            f(view, z);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                if (childAt.getLayoutParams() instanceof in.swiggy.android.commonsui.view.shimmer.a) {
                    e(childAt, z);
                }
                if (childAt instanceof f) {
                    ((f) childAt).setContentLoading(z);
                } else if (childAt.getVisibility() == 0) {
                    h(childAt, z);
                }
                if (z && (childAt instanceof SwiggyCommonRecyclerView)) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) childAt;
                    if (swiggyCommonRecyclerView.u2) {
                        io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) this.f23839e;
                        io.reactivex.processors.c cVar = (io.reactivex.processors.c) this.f23838d;
                        m mVar2 = swiggyCommonRecyclerView.w2;
                        if (mVar2 != null && !mVar2.isDisposed()) {
                            swiggyCommonRecyclerView.w2.dispose();
                        }
                        if (cVar == null) {
                            mVar = null;
                        } else {
                            m mVar3 = new m(swiggyCommonRecyclerView);
                            cVar.a(mVar3);
                            swiggyCommonRecyclerView.w2 = mVar3;
                            mVar = mVar3;
                        }
                        aVar.b(mVar);
                    }
                }
            } else {
                f(childAt, z);
            }
        }
    }

    public b(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f23837c = iFeatureFlags;
    }

    public b(ShimmerFrameLayout shimmerFrameLayout) {
        this.f23836a = false;
        this.b = false;
        this.f23838d = new io.reactivex.processors.c();
        this.f23839e = new io.reactivex.disposables.a();
        this.f23837c = shimmerFrameLayout;
    }

    public b(d dVar, boolean z, Integer num, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z2) {
        this.f23837c = dVar;
        this.f23836a = z;
        this.f23838d = num;
        this.f23839e = bucketKey$BucketKeyValue;
        this.b = z2;
    }

    public b(String str, byte[] bArr) {
        this.f23837c = bArr;
        this.f23839e = str;
        this.f23838d = null;
        this.f23836a = false;
        this.b = true;
    }

    public b(String str, boolean z, Exception exc) {
        this.f23837c = null;
        this.f23839e = str;
        this.f23838d = exc;
        this.f23836a = z;
        this.b = false;
    }
}
