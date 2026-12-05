package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.t;
import in.swiggy.address.formV2.statemanagers.q;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.l0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f27942a;
    public final AddressFormConfig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.address.formV2.repository.addressImages.b f27943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f27944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Application f27945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f27946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f27947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f27948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.address.formV2.analytics.b f27949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f27950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f27951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f27952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f27953m;
    public final q n;
    public final j0 o;
    public final d0 p;
    public final q0 q;
    public final q0 r;
    public final q0 s;
    public final q0 t;
    public final d u;
    public final LinkedHashMap v;
    public final LinkedHashMap w;

    public g(Address address, AddressFormConfig addressFormConfig, in.swiggy.address.formV2.repository.addressImages.b bVar, in.swiggy.android.repositories.interfaces.a aVar, Application application, k kVar, s sVar, IFeatureFlags iFeatureFlags, in.swiggy.address.formV2.statemanagers.f fVar, in.swiggy.address.formV2.analytics.b bVar2) {
        address.getClass();
        addressFormConfig.getClass();
        application.getClass();
        this.f27942a = address;
        this.b = addressFormConfig;
        this.f27943c = bVar;
        this.f27944d = aVar;
        this.f27945e = application;
        this.f27946f = kVar;
        this.f27947g = sVar;
        this.f27948h = iFeatureFlags;
        this.f27949i = bVar2;
        final int i2 = 0;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.statemanagers.buildingPhoto.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                g gVar = this.b;
                switch (i3) {
                    case 0:
                        String value = gVar.f27948h.getValue("images_in_address");
                        if (value == null) {
                            value = "disabled";
                        }
                        return Boolean.valueOf(value.equals("enabled"));
                    default:
                        return com.airbnb.lottie.compose.a.h(gVar.f27948h, "address_s3_nr_logging", false);
                }
            }
        });
        this.f27950j = lazy;
        final int i3 = 1;
        this.f27951k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.statemanagers.buildingPhoto.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                g gVar = this.b;
                switch (i4) {
                    case 0:
                        String value = gVar.f27948h.getValue("images_in_address");
                        if (value == null) {
                            value = "disabled";
                        }
                        return Boolean.valueOf(value.equals("enabled"));
                    default:
                        return com.airbnb.lottie.compose.a.h(gVar.f27948h, "address_s3_nr_logging", false);
                }
            }
        });
        q0 q0VarA = kotlinx.coroutines.flow.i.a(EmptyList.f87280a);
        this.f27952l = q0VarA;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f27953m = e0VarD;
        q qVar = new q(q0VarA, 1);
        this.n = qVar;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.o = j0VarB;
        this.p = kotlinx.coroutines.flow.i.c(j0VarB);
        Boolean bool = Boolean.FALSE;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(bool);
        this.q = q0VarA2;
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.r = q0VarA3;
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(bool);
        this.s = q0VarA4;
        q0 q0VarA5 = kotlinx.coroutines.flow.i.a(null);
        this.t = q0VarA5;
        this.u = new d(kotlinx.coroutines.flow.i.u(new t(fVar.f28015f, i3), ViewModelKt.getViewModelScope(this), l0.f88055a, "Location Photos"), e0VarD, ((Boolean) lazy.getF87262a()).booleanValue(), qVar, kotlinx.coroutines.flow.i.d(q0VarA2), kotlinx.coroutines.flow.i.d(q0VarA3), kotlinx.coroutines.flow.i.d(q0VarA4), kotlinx.coroutines.flow.i.d(q0VarA5));
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
    }

    public static final Object J3(g gVar, kotlin.coroutines.d dVar) {
        k kVar = gVar.f27946f;
        Drawable drawableF = kVar.f(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp);
        drawableF.mutate().setTint(kVar.a(in.swiggy.android.dls.g.errorRed1));
        Object objEmit = gVar.o.emit(new in.swiggy.address.formV2.data.b(new in.swiggy.dls.componentkit.snackbar.datamodels.g("This image is a bit too large. Please choose image under 10MB", (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableF, new com.swiggy.sand.badges.v1.a(11)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 4000L, false, (in.swiggy.android.dls.a) null, 84), AddressFromAnalyticsActions.BUILDING_PHOTO_SIZE_EXCEEDED_SNEAK), dVar);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    public final void K3(String str) {
        LinkedHashMap linkedHashMap = this.w;
        g1 g1Var = (g1) linkedHashMap.get(str);
        if (g1Var != null) {
            g1Var.e(null);
        }
        linkedHashMap.put(str, n.w(ViewModelKt.getViewModelScope(this), this.f27947g.R0(), null, new BuildingPhotoStateManager$launchDownload$1(this, str, null), 2));
    }

    public final void L3(Uri uri, File file) {
        LinkedHashMap linkedHashMap = this.v;
        g1 g1Var = (g1) linkedHashMap.get(uri);
        if (g1Var != null) {
            g1Var.e(null);
        }
        linkedHashMap.put(uri, n.w(ViewModelKt.getViewModelScope(this), this.f27947g.R0(), null, new BuildingPhotoStateManager$launchUploadFromFile$1(this, file, uri, null), 2));
    }

    public final void M3(List list) {
        list.getClass();
        Iterator it = CollectionsKt.w0(list, 3 - ((List) this.f27952l.getValue()).size()).iterator();
        while (it.hasNext()) {
            n.w(ViewModelKt.getViewModelScope(this), this.f27947g.R0(), null, new BuildingPhotoStateManager$prepareAndUpload$1(this, (Uri) it.next(), null), 2);
        }
    }

    public final void N3(Uri uri, UploadState uploadState, String str) {
        q0 q0Var = this.f27952l;
        Iterable<Object> iterable = (Iterable) q0Var.getValue();
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        for (Object aVar : iterable) {
            if (aVar instanceof a) {
                Uri uri2 = ((a) aVar).f27929a;
                if (uri2.equals(uri)) {
                    uploadState.getClass();
                    aVar = new a(uri2, uploadState, str);
                }
            }
            arrayList.add(aVar);
        }
        q0Var.getClass();
        q0Var.l(null, arrayList);
    }

    public final void O3(String str, LoadState loadState, String str2) {
        q0 q0Var = this.f27952l;
        Iterable<Object> iterable = (Iterable) q0Var.getValue();
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        for (Object bVar : iterable) {
            if (bVar instanceof b) {
                String str3 = ((b) bVar).f27931a;
                if (Intrinsics.e(str3, str)) {
                    str3.getClass();
                    loadState.getClass();
                    bVar = new b(str3, loadState, str2);
                }
            }
            arrayList.add(bVar);
        }
        q0Var.getClass();
        q0Var.l(null, arrayList);
    }
}
