package androidx.navigation3.ui;

import android.content.SharedPreferences;
import android.webkit.WebChromeClient;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.ui.q;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.web.k;
import in.swiggy.android.widget.grid.dish.first.compose.a1;
import in.swiggy.android.widget.grid.dish.first.compose.kit.h0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11174a = 2;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f11180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f11182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f11183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f11184l;

    public /* synthetic */ e(k kVar, WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, in.swiggy.android.web.i iVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2) {
        this.b = kVar;
        this.f11175c = fileChooserParams;
        this.f11176d = fVar;
        this.f11177e = iVar;
        this.f11178f = sharedPreferences;
        this.f11179g = iFeatureFlags;
        this.f11180h = kVar2;
        this.f11181i = cVar;
        this.f11182j = aVar;
        this.f11183k = str;
        this.f11184l = aVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f11174a;
        Object obj3 = this.f11181i;
        Object obj4 = this.f11184l;
        Object obj5 = this.f11183k;
        Object obj6 = this.f11182j;
        Object obj7 = this.f11179g;
        Object obj8 = this.f11177e;
        Object obj9 = this.f11176d;
        Object obj10 = this.f11180h;
        Object obj11 = this.f11178f;
        Object obj12 = this.f11175c;
        Object obj13 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                d.c((List) obj13, (q) obj11, (androidx.compose.ui.c) obj7, (Function0) obj10, (List) obj12, (List) obj9, (List) obj8, (Function1) obj3, (Function1) obj6, (Function2) obj5, (o1) obj4, (m) obj, androidx.compose.runtime.j.t(805502977));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodineoutwidgets.di.a.a((List) obj13, (in.swiggy.android.composer.feature.manageAddress.state.f) obj12, (in.swiggy.android.composer.feature.manageAddress.state.e) obj9, (in.swiggy.android.composer.feature.manageAddress.state.g) obj8, (in.swiggy.android.composer.feature.manageAddress.state.a) obj11, (y2) obj7, (y2) obj10, (y2) obj3, (y2) obj6, (in.swiggy.android.composer.feature.manageAddress.state.d) obj5, (y2) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                final k kVar = (k) obj13;
                final WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) obj12;
                final in.swiggy.android.dls.titleBar.delegate.f fVar = (in.swiggy.android.dls.titleBar.delegate.f) obj9;
                final in.swiggy.android.web.i iVar = (in.swiggy.android.web.i) obj8;
                final SharedPreferences sharedPreferences = (SharedPreferences) obj11;
                final IFeatureFlags iFeatureFlags = (IFeatureFlags) obj7;
                final in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) obj10;
                final in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                final in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) obj6;
                final String str = (String) obj5;
                final in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj4;
                in.swiggy.android.permission.d dVar = (in.swiggy.android.permission.d) obj;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj2;
                dVar.getClass();
                lifecycleOwner.getClass();
                dVar.h();
                MutableLiveData mutableLiveData = dVar.f62156f;
                mutableLiveData.removeObservers(lifecycleOwner);
                dVar.f62154d.invoke();
                mutableLiveData.observe(lifecycleOwner, new in.swiggy.android.mvvm.lifecycle.c(13, new Function1() { // from class: in.swiggy.android.web.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj14) {
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj14;
                        boolean zE = Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a);
                        k kVar3 = kVar;
                        WebChromeClient.FileChooserParams fileChooserParams2 = fileChooserParams;
                        in.swiggy.android.dls.titleBar.delegate.f fVar2 = fVar;
                        i iVar2 = iVar;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        IFeatureFlags iFeatureFlags2 = iFeatureFlags;
                        in.swiggy.android.mvvm.services.k kVar4 = kVar2;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar;
                        in.swiggy.android.commons.utils.a aVar3 = aVar;
                        String str2 = str;
                        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2;
                        if (zE) {
                            kVar3.j1(fileChooserParams2, fVar2, true, iVar2, sharedPreferences2, iFeatureFlags2, kVar4, cVar2, aVar3, str2, aVar4);
                        } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                            kVar3.j1(fileChooserParams2, fVar2, false, iVar2, sharedPreferences2, iFeatureFlags2, kVar4, cVar2, aVar3, str2, aVar4);
                        } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                            p.j();
                            return null;
                        }
                        return Unit.f87273a;
                    }
                }));
                break;
            default:
                ((Integer) obj2).getClass();
                a1.a((h0) obj13, (in.swiggy.android.dls.imageloading.a) obj12, (q) obj11, (Function0) obj10, (Function0) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(h0 h0Var, in.swiggy.android.dls.imageloading.a aVar, q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function1 function7, int i2) {
        this.b = h0Var;
        this.f11175c = aVar;
        this.f11178f = qVar;
        this.f11180h = function0;
        this.f11176d = function1;
        this.f11177e = function2;
        this.f11179g = function3;
        this.f11182j = function4;
        this.f11183k = function5;
        this.f11184l = function6;
        this.f11181i = function7;
    }

    public /* synthetic */ e(List list, q qVar, androidx.compose.ui.c cVar, Function0 function0, List list2, List list3, List list4, Function1 function1, Function1 function2, Function2 function3, o1 o1Var, int i2) {
        this.b = list;
        this.f11178f = qVar;
        this.f11179g = cVar;
        this.f11180h = function0;
        this.f11175c = list2;
        this.f11176d = list3;
        this.f11177e = list4;
        this.f11181i = function1;
        this.f11182j = function2;
        this.f11183k = function3;
        this.f11184l = o1Var;
    }

    public /* synthetic */ e(List list, in.swiggy.android.composer.feature.manageAddress.state.f fVar, in.swiggy.android.composer.feature.manageAddress.state.e eVar, in.swiggy.android.composer.feature.manageAddress.state.g gVar, in.swiggy.android.composer.feature.manageAddress.state.a aVar, y2 y2Var, y2 y2Var2, y2 y2Var3, y2 y2Var4, in.swiggy.android.composer.feature.manageAddress.state.d dVar, y2 y2Var5, int i2) {
        this.b = list;
        this.f11175c = fVar;
        this.f11176d = eVar;
        this.f11177e = gVar;
        this.f11178f = aVar;
        this.f11179g = y2Var;
        this.f11180h = y2Var2;
        this.f11181i = y2Var3;
        this.f11182j = y2Var4;
        this.f11183k = dVar;
        this.f11184l = y2Var5;
    }
}
