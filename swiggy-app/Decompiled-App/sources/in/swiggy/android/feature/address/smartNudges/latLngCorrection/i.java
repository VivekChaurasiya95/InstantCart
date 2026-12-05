package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.apputils.DummyMapAddressConfiguration;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.network.models.NudgeAction;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import in.swiggy.android.w;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends ViewModel implements in.swiggy.android.feature.address.c {
    public final in.swiggy.android.mvvm.viewmodels.address.a A;
    public final ObservableBoolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.c f47708a;
    public final in.swiggy.android.tejas.feature.address.v2.usecase.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f47709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f47710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f47711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.recommends.b f47712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.address.d f47713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f47714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f47715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f47716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.core.imagecapture.k f47717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.navigation.i f47718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Address f47719m;
    public u1 n;
    public ConsumerSingleObserver o;
    public u1 p;
    public u1 q;
    public final io.ktor.client.plugins.api.c r;
    public LatLng s;
    public final in.swiggy.android.swiggylocation.location.a t;
    public final h u;
    public final h v;
    public final h w;
    public final h x;
    public final h y;
    public final DummyMapAddressConfiguration z;

    public i(in.swiggy.android.tejas.feature.address.v2.usecase.c cVar, in.swiggy.android.tejas.feature.address.v2.usecase.g gVar, in.swiggy.android.repositories.interfaces.a aVar, k kVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.tejas.feature.recommends.b bVar2, in.swiggy.android.feature.address.d dVar, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar2) {
        gVar.getClass();
        aVar.getClass();
        kVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        this.f47708a = cVar;
        this.b = gVar;
        this.f47709c = aVar;
        this.f47710d = kVar;
        this.f47711e = bVar;
        this.f47712f = bVar2;
        this.f47713g = dVar;
        this.f47714h = iFeatureFlags;
        this.f47715i = new androidx.constraintlayout.core.motion.utils.f(4);
        this.f47716j = new j(kVar);
        this.f47717k = new androidx.camera.core.imagecapture.k(aVar2);
        this.r = new io.ktor.client.plugins.api.c(23);
        in.swiggy.android.swiggylocation.location.a aVar3 = new in.swiggy.android.swiggylocation.location.a(Color.parseColor("#26FF5200"));
        aVar3.f64758d = 18.0f;
        this.t = aVar3;
        h hVar = new h(this, 2);
        this.u = hVar;
        this.v = new h(this, 0);
        this.w = new h(this, 3);
        this.x = new h(this, 4);
        this.y = new h(this, 5);
        this.z = new DummyMapAddressConfiguration(true);
        this.A = new in.swiggy.android.mvvm.viewmodels.address.a(hVar, new l(26, this, "map-search-bar"), iFeatureFlags);
        this.B = new ObservableBoolean(false);
    }

    public static final void J3(i iVar, Nudge nudge, String str) {
        MutableLiveData mutableLiveData = (MutableLiveData) iVar.f47715i.f9036i;
        k kVar = iVar.f47710d;
        mutableLiveData.setValue(new a(kVar.getString(m.oops_something_went_wrong), kVar.getString(m.unable_to_fetch_your_location), kVar.getString(m.go_back), kVar.getString(w.retry), new h(iVar, 1), new t(29, iVar, nudge, str)));
    }

    public final void K3(LatLng latLng, boolean z) {
        androidx.navigation.i iVar = this.f47718l;
        if (iVar != null) {
            iVar.f10992a = z;
        }
        float f2 = ((double) b0.D(latLng, in.swiggy.android.tejas.commons.oldapi.utils.a.FAILURE_DEFAULT_LOCATION)) < 100.0d ? 4.0f : 18.0f;
        androidx.navigation.i iVar2 = this.f47718l;
        if (iVar2 != null) {
            iVar2.a(latLng, f2);
        }
    }

    public final androidx.constraintlayout.core.motion.utils.f L3() {
        return this.f47715i;
    }

    public final j M3() {
        return this.f47716j;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    public final void N3(in.swiggy.android.tejas.feature.recommends.i iVar, LatLng latLng, Address address, boolean z) {
        String shortName;
        in.swiggy.android.tejas.feature.recommends.a aVar;
        in.swiggy.android.tejas.feature.recommends.a aVar2;
        String shortName2;
        in.swiggy.android.tejas.feature.recommends.a aVar3;
        in.swiggy.android.tejas.feature.recommends.a aVar4;
        in.swiggy.android.tejas.feature.recommends.a aVar5;
        String str;
        String str2;
        String shortName3;
        String shortName4;
        List bounds;
        String shortName5;
        io.ktor.client.plugins.api.c cVar = this.r;
        HashMap map = (HashMap) cVar.b;
        iVar.getClass();
        List places = iVar.getPlaces();
        List list = places;
        GeocodedAddress geocodedAddress = null;
        geocodedAddress = null;
        if (list != null && !list.isEmpty()) {
            in.swiggy.android.tejas.feature.recommends.c cVar2 = (in.swiggy.android.tejas.feature.recommends.c) places.get(0);
            List<in.swiggy.android.tejas.feature.recommends.a> addressComponents = cVar2.getAddressComponents();
            map.clear();
            if (addressComponents != null) {
                for (in.swiggy.android.tejas.feature.recommends.a aVar6 : addressComponents) {
                    List types = aVar6.getTypes();
                    if (types != null) {
                        Iterator it = types.iterator();
                        while (it.hasNext()) {
                            map.put((String) it.next(), aVar6);
                        }
                    }
                }
            }
            String address2 = cVar2.getAddress();
            if (address2 == null) {
                address2 = "";
            }
            in.swiggy.android.tejas.feature.recommends.a aVar7 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
            if (aVar7 == null || (shortName = aVar7.getShortName()) == null) {
                shortName = "";
            }
            in.swiggy.android.tejas.feature.recommends.a aVar8 = (in.swiggy.android.tejas.feature.recommends.a) map.get("premise");
            if (aVar8 == null || (shortName2 = aVar8.getShortName()) == null) {
                aVar = (in.swiggy.android.tejas.feature.recommends.a) map.get("sublocality");
                if (aVar != null || (shortName2 = aVar.getShortName()) == null) {
                    aVar2 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                    if (aVar2 != null) {
                        shortName2 = aVar2.getShortName();
                    } else {
                        shortName2 = null;
                    }
                    if (shortName2 == null) {
                        aVar3 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                        if (aVar3 != null) {
                            shortName2 = aVar3.getShortName();
                        } else {
                            shortName2 = null;
                        }
                        if (shortName2 == null) {
                            aVar4 = (in.swiggy.android.tejas.feature.recommends.a) map.get("administrative_area_level_2");
                            if (aVar4 != null) {
                                shortName2 = aVar4.getShortName();
                            } else {
                                shortName2 = null;
                            }
                            if (shortName2 == null) {
                                aVar5 = (in.swiggy.android.tejas.feature.recommends.a) map.get("administrative_area_level_1");
                                if (aVar5 != null) {
                                    shortName2 = aVar5.getShortName();
                                } else {
                                    shortName2 = null;
                                }
                                if (shortName2 == null) {
                                    shortName2 = "";
                                }
                            }
                        }
                    }
                }
            } else {
                in.swiggy.android.tejas.feature.recommends.a aVar9 = (in.swiggy.android.tejas.feature.recommends.a) map.get("premise");
                List bounds2 = aVar9 != null ? aVar9.getBounds() : null;
                if (bounds2 == null || bounds2.isEmpty()) {
                    aVar = (in.swiggy.android.tejas.feature.recommends.a) map.get("sublocality");
                    if (aVar != null) {
                        aVar2 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                        if (aVar2 != null) {
                            shortName2 = aVar2.getShortName();
                        } else {
                            shortName2 = null;
                        }
                        if (shortName2 == null) {
                            aVar3 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                            if (aVar3 != null) {
                                shortName2 = aVar3.getShortName();
                            } else {
                                shortName2 = null;
                            }
                            if (shortName2 == null) {
                                aVar4 = (in.swiggy.android.tejas.feature.recommends.a) map.get("administrative_area_level_2");
                                if (aVar4 != null) {
                                    shortName2 = aVar4.getShortName();
                                } else {
                                    shortName2 = null;
                                }
                                if (shortName2 == null) {
                                    aVar5 = (in.swiggy.android.tejas.feature.recommends.a) map.get("administrative_area_level_1");
                                    if (aVar5 != null) {
                                        shortName2 = aVar5.getShortName();
                                    } else {
                                        shortName2 = null;
                                    }
                                    if (shortName2 == null) {
                                        shortName2 = "";
                                    }
                                }
                            }
                        }
                    } else {
                        aVar2 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                        if (aVar2 != null) {
                            shortName2 = aVar2.getShortName();
                        } else {
                            shortName2 = null;
                        }
                        if (shortName2 == null) {
                            aVar3 = (in.swiggy.android.tejas.feature.recommends.a) map.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                            if (aVar3 != null) {
                                shortName2 = aVar3.getShortName();
                            } else {
                                shortName2 = null;
                            }
                            if (shortName2 == null) {
                                aVar4 = (in.swiggy.android.tejas.feature.recommends.a) map.get("administrative_area_level_2");
                                if (aVar4 != null) {
                                    shortName2 = aVar4.getShortName();
                                } else {
                                    shortName2 = null;
                                }
                                if (shortName2 == null) {
                                    aVar5 = (in.swiggy.android.tejas.feature.recommends.a) map.get("administrative_area_level_1");
                                    if (aVar5 != null) {
                                        shortName2 = aVar5.getShortName();
                                    } else {
                                        shortName2 = null;
                                    }
                                    if (shortName2 == null) {
                                        shortName2 = "";
                                    }
                                }
                            }
                        }
                    }
                }
            }
            in.swiggy.android.tejas.feature.recommends.a aVar10 = (in.swiggy.android.tejas.feature.recommends.a) map.get("postal_code");
            if (aVar10 == null || (shortName5 = aVar10.getShortName()) == null) {
                str = shortName2;
                str2 = "";
            } else {
                String str3 = shortName2;
                str2 = shortName5;
                str = str3;
            }
            GeocodedAddress geocodedAddress2 = new GeocodedAddress(latLng, address2, shortName, str, str2);
            List<in.swiggy.android.tejas.feature.recommends.a> addressComponents2 = cVar2.getAddressComponents();
            ArrayList arrayList = new ArrayList();
            if (addressComponents2 != null) {
                for (in.swiggy.android.tejas.feature.recommends.a aVar11 : addressComponents2) {
                    List types2 = aVar11.getTypes();
                    if (types2 != null) {
                        Iterator it2 = types2.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.e((String) it2.next(), "nearby") && (shortName4 = aVar11.getShortName()) != null && (bounds = aVar11.getBounds()) != null) {
                                arrayList.add(new in.swiggy.android.feature.address.reverseGeocode.a(latLng, shortName4, bounds));
                            }
                        }
                    }
                }
            }
            cVar.f85983c = arrayList;
            ArrayList arrayList2 = new ArrayList();
            in.swiggy.android.tejas.feature.recommends.a aVar12 = (in.swiggy.android.tejas.feature.recommends.a) map.get("premise");
            if (aVar12 != null && (shortName3 = aVar12.getShortName()) != null) {
                in.swiggy.android.tejas.feature.recommends.a aVar13 = (in.swiggy.android.tejas.feature.recommends.a) map.get("premise");
                List bounds3 = aVar13 != null ? aVar13.getBounds() : null;
                if (bounds3 != null) {
                    arrayList2.add(new in.swiggy.android.feature.address.reverseGeocode.a(latLng, shortName3, bounds3));
                }
            }
            cVar.f85984d = arrayList2;
            geocodedAddress = geocodedAddress2;
        }
        if (geocodedAddress != null) {
            if (z) {
                Address.INSTANCE.getClass();
                Address.Companion.a(address, geocodedAddress);
                this.f47719m = address;
                S3();
            }
            ((MutableLiveData) this.f47715i.f9030c).setValue(Boolean.TRUE);
            this.f47716j.f47720a.f(false);
        }
    }

    public final void O3(Nudge nudge, String str) {
        kotlinx.coroutines.flow.i.o(new n(new q(new q(new LatLngCorrectionViewModel$init$1(this, null), this.f47708a.b(str)), new LatLngCorrectionViewModel$init$2(this, nudge, str, null), 3), new LatLngCorrectionViewModel$init$3(this, nudge, str, null), 1), ViewModelKt.getViewModelScope(this));
        this.B.f(com.facebook.appevents.j.O(this.f47714h.getValue("search_bar_on_map_enabled"), false));
    }

    public final void P3(int i2, int i3, Intent intent) {
        if (i2 == 147 && i3 == -1) {
            if (Intrinsics.e(intent != null ? Boolean.valueOf(intent.getBooleanExtra("pickCurrentLocation", false)) : null, Boolean.TRUE)) {
                this.x.invoke();
                return;
            }
            String stringExtra = intent != null ? intent.getStringExtra("placeId") : null;
            if (stringExtra != null) {
                com.google.android.play.core.appupdate.b.u0(stringExtra, new f(this, 1));
            }
        }
    }

    public final void Q3(float f2) {
        in.swiggy.android.swiggylocation.location.a aVar = this.t;
        if (f2 == aVar.f64758d) {
            return;
        }
        if (f2 > 18.0f) {
            aVar.f64760f = Math.pow(2.0d, f2 - 18.0f);
            aVar.f64759e = 1.0d;
        } else {
            aVar.f64760f = 1.0d;
            aVar.f64759e = Math.pow(2.0d, 18.0f - f2);
        }
        aVar.f64758d = f2;
    }

    public final void R3(LatLng latLng, boolean z) {
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.n = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new LatLngCorrectionViewModel$performReverseGeocode$1(this, latLng, z, null), 3);
    }

    public final void S3() {
        String area;
        String addressString;
        Address address = this.f47719m;
        String str = "";
        if (address == null || (area = address.getArea()) == null) {
            area = "";
        }
        Address address2 = this.f47719m;
        if (address2 != null && (addressString = address2.getAddressString()) != null) {
            str = addressString;
        }
        j jVar = this.f47716j;
        jVar.f47721c.f(area);
        jVar.f47722d.f(str);
    }

    public final void T3() {
        Address address = this.f47719m;
        if (address == null) {
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f47711e).f85010f.getValue()).f84864a;
            CameraPosition cameraPosition = new CameraPosition(new LatLng(eVar.f85061a, eVar.b), 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 320.0f);
            androidx.navigation.i iVar = this.f47718l;
            if (iVar != null) {
                ((com.google.android.gms.maps.g) iVar.f10993c).i(in.swiggy.android.utils.toolargetool.d.v(cameraPosition));
                return;
            }
            return;
        }
        LatLng latLng = new LatLng(address.getLatitude(), address.getLongitude());
        CameraPosition cameraPosition2 = new CameraPosition(latLng, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 320.0f);
        androidx.navigation.i iVar2 = this.f47718l;
        if (iVar2 != null) {
            ((com.google.android.gms.maps.g) iVar2.f10993c).i(in.swiggy.android.utils.toolargetool.d.v(cameraPosition2));
        }
        com.bumptech.glide.f.n(200L, new l(25, this, latLng));
        S3();
        androidx.navigation.i iVar3 = this.f47718l;
        if (iVar3 != null) {
            com.google.android.gms.maps.g gVar = (com.google.android.gms.maps.g) iVar3.f10993c;
            gVar.l(new in.swiggy.android.feature.address.b(iVar3));
            gVar.m(new in.swiggy.android.feature.address.b(iVar3));
            gVar.n(new in.swiggy.android.feature.address.b(iVar3));
        }
    }

    public final void U3(List list) {
        Double dValueOf;
        Object next;
        Object next2;
        String suggestedValue;
        String suggestedValue2;
        if (list != null && list.size() >= 2) {
            try {
                kotlin.k kVar = Result.b;
                Iterator it = list.iterator();
                do {
                    dValueOf = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((NudgeAction) next).getTargetField(), in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE));
                NudgeAction nudgeAction = (NudgeAction) next;
                Double dValueOf2 = (nudgeAction == null || (suggestedValue2 = nudgeAction.getSuggestedValue()) == null) ? null : Double.valueOf(Double.parseDouble(suggestedValue2));
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.e(((NudgeAction) next2).getTargetField(), in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE));
                NudgeAction nudgeAction2 = (NudgeAction) next2;
                if (nudgeAction2 != null && (suggestedValue = nudgeAction2.getSuggestedValue()) != null) {
                    dValueOf = Double.valueOf(Double.parseDouble(suggestedValue));
                }
                if (dValueOf2 != null && dValueOf != null) {
                    this.s = new LatLng(dValueOf2.doubleValue(), dValueOf.doubleValue());
                }
                kotlin.k kVar2 = Result.b;
            } catch (Throwable th) {
                kotlin.k kVar3 = Result.b;
                new Result.Failure(th);
            }
        }
        if (this.s == null) {
            j jVar = this.f47716j;
            ObservableField observableField = jVar.f47724f;
            int i2 = m.order_delivered_here;
            k kVar4 = this.f47710d;
            observableField.f(kVar4.getString(i2));
            jVar.f47725g.f(kVar4.getString(m.verify_pin_placed_correctly));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ValueAnimator valueAnimator = this.t.f64761g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ConsumerSingleObserver consumerSingleObserver = this.o;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
    }
}
