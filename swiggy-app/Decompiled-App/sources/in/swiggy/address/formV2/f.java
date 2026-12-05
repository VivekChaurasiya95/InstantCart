package in.swiggy.address.formV2;

import android.content.Intent;
import android.provider.ContactsContract;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.work.impl.model.p;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.address.searchLocation.service.navigation.n;
import in.swiggy.address.searchLocation.service.navigation.o;
import in.swiggy.android.activities.RequestAddressActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import in.swiggy.android.dls.titleBar.delegate.ReverseScrollSignal;
import in.swiggy.android.dls.titleBar.state.t;
import in.swiggy.android.feature.collection.CollectionFragment;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27851a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f27852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f27853d;

    public f(DlsTitleBar dlsTitleBar, float f2, CollectionFragment collectionFragment) {
        this.f27851a = 3;
        this.f27853d = dlsTitleBar;
        this.f27852c = f2;
        this.b = collectionFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f27851a;
        Object obj2 = this.b;
        KeyEvent.Callback callback = this.f27853d;
        switch (i2) {
            case 0:
                in.swiggy.address.formV2.data.c cVar = (in.swiggy.address.formV2.data.c) obj;
                AddressFormActivityV2 addressFormActivityV2 = (AddressFormActivityV2) callback;
                if (Intrinsics.e(cVar, in.swiggy.address.formV2.data.a.f27841a)) {
                    addressFormActivityV2.z.a(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
                } else {
                    if (!(cVar instanceof in.swiggy.address.formV2.data.b)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVar = addressFormActivityV2.p;
                    if (eVar != null) {
                        eVar.b();
                    }
                    in.swiggy.address.formV2.data.b bVar = (in.swiggy.address.formV2.data.b) cVar;
                    in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = bVar.f27842a;
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e((View) obj2, gVar, null, this.f27852c, false, 20);
                    addressFormActivityV2.p = eVarE;
                    eVarE.c();
                    m mVarD0 = addressFormActivityV2.D0();
                    String str = gVar.f82056a;
                    AddressFromAnalyticsActions addressFromAnalyticsActions = bVar.b;
                    mVarD0.getClass();
                    str.getClass();
                    in.swiggy.address.formV2.analytics.b bVar2 = mVarD0.f27868i;
                    bVar2.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    in.swiggy.address.formV2.analytics.b.j(bVar2, "impression-toast", new z(linkedHashMap).toString(), null, 12);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.address.requestAddress.navigation.d dVar2 = (in.swiggy.address.requestAddress.navigation.d) obj;
                RequestAddressActivity requestAddressActivity = (RequestAddressActivity) callback;
                if (dVar2 instanceof in.swiggy.address.requestAddress.navigation.f) {
                    String str2 = ((in.swiggy.address.requestAddress.navigation.f) dVar2).f28403a;
                    int i3 = RequestAddressActivity.s;
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.TEXT", str2);
                        intent.setType("text/plain");
                        requestAddressActivity.startActivity(Intent.createChooser(intent, requestAddressActivity.getString(in.swiggy.android.commonapp.m.ofo_share_your_address_link_title)));
                        break;
                    } catch (Exception unused) {
                    }
                } else {
                    if (!(dVar2 instanceof in.swiggy.address.requestAddress.navigation.g)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVar2 = requestAddressActivity.o;
                    if (eVar2 != null) {
                        eVar2.b();
                    }
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVarE2 = in.swiggy.dls.componentkit.snackbar.helpers.c.e((View) obj2, ((in.swiggy.address.requestAddress.navigation.g) dVar2).f28404a, null, this.f27852c, false, 4);
                    requestAddressActivity.o = eVarE2;
                    eVarE2.c();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.address.searchLocation.service.navigation.l lVar = (in.swiggy.address.searchLocation.service.navigation.l) obj;
                SearchLocationActivityV3 searchLocationActivityV3 = (SearchLocationActivityV3) callback;
                if (Intrinsics.e(lVar, in.swiggy.address.searchLocation.service.navigation.i.f28523a)) {
                    int i4 = SearchLocationActivityV3.B;
                    searchLocationActivityV3.C0().U3();
                } else if (lVar instanceof o) {
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVar3 = searchLocationActivityV3.t;
                    if (eVar3 != null) {
                        eVar3.b();
                    }
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVarE3 = in.swiggy.dls.componentkit.snackbar.helpers.c.e((View) obj2, ((o) lVar).f28529a, null, this.f27852c, false, 4);
                    searchLocationActivityV3.t = eVarE3;
                    eVarE3.c();
                } else {
                    try {
                        if (lVar instanceof n) {
                            String str3 = ((n) lVar).f28528a;
                            int i5 = SearchLocationActivityV3.B;
                            Intent intent2 = new Intent("android.intent.action.SEND");
                            intent2.putExtra("android.intent.extra.TEXT", str3);
                            intent2.setType("text/plain");
                            searchLocationActivityV3.startActivity(Intent.createChooser(intent2, searchLocationActivityV3.getString(in.swiggy.android.commonapp.m.ofo_share_your_address_link_title)));
                        } else {
                            if (!Intrinsics.e(lVar, in.swiggy.address.searchLocation.service.navigation.j.f28524a)) {
                                p.j();
                                return null;
                            }
                            int i6 = SearchLocationActivityV3.B;
                            String strO = androidx.camera.camera2.internal.l.o(searchLocationActivityV3.C0().L3().f28489c, searchLocationActivityV3.C0().L3().b);
                            Intent intent3 = new Intent("android.intent.action.SEND");
                            intent3.putExtra("android.intent.extra.TEXT", strO);
                            intent3.setType("text/plain");
                            searchLocationActivityV3.startActivity(Intent.createChooser(intent3, searchLocationActivityV3.getString(in.swiggy.android.commonapp.m.request_address_link_title)));
                        }
                        break;
                    } catch (Exception unused2) {
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.feature.collection.titleBar.controller.f fVar = (in.swiggy.android.feature.collection.titleBar.controller.f) obj;
                DlsTitleBar dlsTitleBar = (DlsTitleBar) callback;
                CollectionFragment collectionFragment = (CollectionFragment) obj2;
                if (fVar instanceof in.swiggy.android.feature.collection.titleBar.controller.e) {
                    dlsTitleBar.setTitleBarState(((in.swiggy.android.feature.collection.titleBar.controller.e) fVar).f48224a);
                } else {
                    boolean z = fVar instanceof in.swiggy.android.feature.collection.titleBar.controller.c;
                    float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (z) {
                        float f2 = ((in.swiggy.android.feature.collection.titleBar.controller.c) fVar).f48222a;
                        com.airbnb.lottie.animation.keyframe.d dVar3 = dlsTitleBar.f45272c;
                        t tVar = dlsTitleBar.f45271a;
                        if (tVar != null) {
                            if (tVar == null) {
                                Intrinsics.l("titleBarState");
                                throw null;
                            }
                            b0 b0Var = tVar.f45326h;
                            if ((b0Var instanceof in.swiggy.android.dls.titleBar.state.m ? (in.swiggy.android.dls.titleBar.state.m) b0Var : null) != null) {
                                float f3 = dVar3.f14077a;
                                float f4 = 30.0f * this.f27852c;
                                if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    fC = r.c(f2 / f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                }
                                float f5 = ((int) (fC * 100.0f)) / 100.0f;
                                dVar3.f14077a = f5;
                                if (f5 != f3) {
                                    t tVar2 = dlsTitleBar.f45271a;
                                    if (tVar2 == null) {
                                        Intrinsics.l("titleBarState");
                                        throw null;
                                    }
                                    dlsTitleBar.q(tVar2);
                                }
                            }
                        }
                        CollectionFragment.A1(collectionFragment);
                    } else {
                        if (!(fVar instanceof in.swiggy.android.feature.collection.titleBar.controller.d)) {
                            p.j();
                            return null;
                        }
                        ReverseScrollSignal reverseScrollSignal = ((in.swiggy.android.feature.collection.titleBar.controller.d) fVar).f48223a;
                        LinearLayout linearLayout = ((r1) collectionFragment.t1()).l2;
                        linearLayout.getClass();
                        in.swiggy.android.feature.collection.n nVar = new in.swiggy.android.feature.collection.n(collectionFragment, 15);
                        dlsTitleBar.getClass();
                        reverseScrollSignal.getClass();
                        t tVar3 = dlsTitleBar.f45271a;
                        if (tVar3 != null) {
                            if (tVar3 == null) {
                                Intrinsics.l("titleBarState");
                                throw null;
                            }
                            b0 b0Var2 = tVar3.f45326h;
                            if ((b0Var2 instanceof in.swiggy.android.dls.titleBar.state.n ? (in.swiggy.android.dls.titleBar.state.n) b0Var2 : null) != null) {
                                in.swiggy.android.dls.titleBar.delegate.f fVar2 = dlsTitleBar.f45273d;
                                fVar2.getClass();
                                linearLayout.animate().cancel();
                                int i7 = in.swiggy.android.dls.titleBar.delegate.e.f45291a[reverseScrollSignal.ordinal()];
                                if (i7 == 1) {
                                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    linearLayout.setAlpha(1.0f);
                                    linearLayout.setVisibility(0);
                                    nVar.invoke(Boolean.TRUE);
                                } else if (i7 == 2) {
                                    linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    linearLayout.setVisibility(8);
                                    nVar.invoke(Boolean.FALSE);
                                } else {
                                    if (i7 != 3) {
                                        p.j();
                                        return null;
                                    }
                                    linearLayout.setTranslationY(-linearLayout.getHeight());
                                    linearLayout.setVisibility(0);
                                    linearLayout.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(400L).setInterpolator((androidx.interpolator.view.animation.b) fVar2.b).withEndAction(new in.swiggy.android.commonsui.swipeslider.e(new in.swiggy.android.dataencryption.c(nVar, 22), 12)).start();
                                }
                            }
                        }
                        CollectionFragment.A1(collectionFragment);
                    }
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(DaggerAppCompatActivity daggerAppCompatActivity, View view, float f2, int i2) {
        this.f27851a = i2;
        this.f27853d = daggerAppCompatActivity;
        this.b = view;
        this.f27852c = f2;
    }
}
