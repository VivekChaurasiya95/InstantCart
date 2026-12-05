package in.swiggy.android.swiggylynx.webchromeclient;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.PermissionRequest;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.v0;
import app.rive.runtime.kotlin.RiveAnimationView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.ui.fragment.e;
import in.swiggy.android.commonsui.utils.dls.g;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.overlays.dialog.AppRatingDialog;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.edm.model.RatingSource;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.APIFailureCase;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeConfirmDialogFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.track.databinding.j0;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.track.i;
import in.swiggy.android.track.n;
import in.swiggy.android.track.v4.data.mapwidget.model.MapSourceDestinationPolylineType;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;
import in.swiggy.android.track.v4.deeplink.impl.f;
import in.swiggy.android.track.v4.fragment.RatingHalfCardFragment;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.navigation.a0;
import in.swiggy.android.track.v4.navigation.b0;
import in.swiggy.android.track.v4.navigation.b1;
import in.swiggy.android.track.v4.navigation.c0;
import in.swiggy.android.track.v4.navigation.c1;
import in.swiggy.android.track.v4.navigation.d1;
import in.swiggy.android.track.v4.navigation.e1;
import in.swiggy.android.track.v4.navigation.f0;
import in.swiggy.android.track.v4.navigation.f1;
import in.swiggy.android.track.v4.navigation.g0;
import in.swiggy.android.track.v4.navigation.g1;
import in.swiggy.android.track.v4.navigation.h0;
import in.swiggy.android.track.v4.navigation.h1;
import in.swiggy.android.track.v4.navigation.i0;
import in.swiggy.android.track.v4.navigation.i1;
import in.swiggy.android.track.v4.navigation.k;
import in.swiggy.android.track.v4.navigation.k0;
import in.swiggy.android.track.v4.navigation.k1;
import in.swiggy.android.track.v4.navigation.l;
import in.swiggy.android.track.v4.navigation.l0;
import in.swiggy.android.track.v4.navigation.l1;
import in.swiggy.android.track.v4.navigation.m0;
import in.swiggy.android.track.v4.navigation.n0;
import in.swiggy.android.track.v4.navigation.o;
import in.swiggy.android.track.v4.navigation.p;
import in.swiggy.android.track.v4.navigation.p0;
import in.swiggy.android.track.v4.navigation.q;
import in.swiggy.android.track.v4.navigation.q0;
import in.swiggy.android.track.v4.navigation.r0;
import in.swiggy.android.track.v4.navigation.s0;
import in.swiggy.android.track.v4.navigation.t;
import in.swiggy.android.track.v4.navigation.t0;
import in.swiggy.android.track.v4.navigation.u;
import in.swiggy.android.track.v4.navigation.u0;
import in.swiggy.android.track.v4.navigation.w0;
import in.swiggy.android.track.v4.navigation.x;
import in.swiggy.android.track.v4.navigation.x0;
import in.swiggy.android.track.v4.navigation.y0;
import in.swiggy.android.track.v4.navigation.z0;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.service.d0;
import in.swiggy.android.track.v4.service.e0;
import in.swiggy.android.track.v4.service.s;
import in.swiggy.android.track.v4.service.v;
import in.swiggy.android.track.v4.service.y;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66098a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f66098a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v178, types: [android.view.ViewTreeObserver$OnGlobalLayoutListener, in.swiggy.android.track.v4.service.y] */
    private final Object a(Object obj) {
        int i2;
        int i3;
        boolean zF;
        Integer numA;
        in.swiggy.android.track.v4.data.mapwidget.model.a aVar;
        Object objB;
        View viewInflate;
        com.facebook.appevents.cloudbridge.c m2Var;
        com.facebook.appevents.cloudbridge.c m2Var2;
        ThemeType themeType;
        f2 f2Var = (f2) this.b;
        e0 e0Var = (e0) f2Var.b;
        dagger.a aVar2 = (dagger.a) f2Var.f1071f;
        final s sVar = (s) f2Var.f1069d;
        final d0 d0Var = (d0) f2Var.f1068c;
        p0 p0Var = (p0) obj;
        p0Var.getClass();
        int i4 = 2;
        int i5 = 1;
        int i6 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (p0Var instanceof l1) {
            TrackOrderType trackOrderType = ((l1) p0Var).f66886a;
            e0Var.getClass();
            FragmentActivity activity = e0Var.f67164a.getActivity();
            if (activity != null) {
                String string = activity.getString(n.pn_permission_title);
                string.getClass();
                String string2 = activity.getString(n.pn_permission_description);
                string2.getClass();
                String string3 = activity.getString(n.settings_cta);
                String string4 = activity.getString(n.cancel_cta);
                if (trackOrderType == TrackOrderType.INSTAMART) {
                    themeType = ThemeType.INSTAMART_LIGHT;
                } else {
                    AppType appTypeA = ((d) e0Var.f67165c).a();
                    appTypeA.getClass();
                    int i7 = in.swiggy.android.apputils.b.f30287a[appTypeA.ordinal()];
                    if (i7 != 1) {
                        themeType = i7 != 2 ? ThemeType.DEFAULT : ThemeType.TOING;
                    } else {
                        themeType = ThemeType.INSTAMART_LIGHT;
                    }
                }
                CustomDialogV4 customDialogV4N = e.N(string, string2, string3, string4, themeType, 832);
                try {
                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, ((AppCompatActivity) activity).getSupportFragmentManager(), "PN_DIALOG_TAG", false);
                    customDialogV4N.Q = new m(21, activity, e0Var);
                } catch (Exception e2) {
                    w.l("e0", e2);
                }
            }
        } else if (p0Var instanceof h1) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = e0Var.f67164a;
            trackOrderFragmentV4.getClass();
            FragmentActivity activity2 = trackOrderFragmentV4.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        } else {
            int i8 = 3;
            if (p0Var instanceof k1) {
                String str = ((k1) p0Var).f66882a;
                e0Var.getClass();
                str.getClass();
                TrackOrderFragmentV4 trackOrderFragmentV5 = e0Var.f67164a;
                v vVar = new v(i8, e0Var, str);
                trackOrderFragmentV5.getClass();
                FragmentActivity activity3 = trackOrderFragmentV5.getActivity();
                if (activity3 != null) {
                    vVar.invoke(activity3);
                }
            } else if (p0Var instanceof i1) {
                i1 i1Var = (i1) p0Var;
                ((f) f2Var.f1070e).a(i1Var.f66874a, i1Var.b, i1Var.f66875c);
            } else if (p0Var instanceof c0) {
                boolean z = ((c0) p0Var).f66856a;
                TrackOrderFragmentV4 trackOrderFragmentV6 = d0Var.f67151c;
                trackOrderFragmentV6.getClass();
                FragmentActivity activity4 = trackOrderFragmentV6.getActivity();
                if (activity4 != null) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.i0(activity4, true);
                }
                d0Var.d().V.f10142e.setBackgroundColor(-1);
                if (z) {
                    FragmentActivity activity5 = trackOrderFragmentV6.getActivity();
                    Window window = activity5 != null ? activity5.getWindow() : null;
                    View decorView = window != null ? window.getDecorView() : null;
                    if (window != null && decorView != null) {
                        androidx.appcompat.app.v vVar2 = new androidx.appcompat.app.v(decorView);
                        int i9 = Build.VERSION.SDK_INT;
                        if (i9 >= 35) {
                            m2Var2 = new o2(window, vVar2);
                        } else if (i9 >= 30) {
                            m2Var2 = new n2(window, vVar2);
                        } else {
                            m2Var2 = i9 >= 26 ? new m2(window, vVar2) : new l2(window, vVar2);
                        }
                        m2Var2.B();
                        m2Var2.Z(false);
                    }
                }
            } else {
                int i10 = 5;
                if (p0Var instanceof in.swiggy.android.track.v4.navigation.m) {
                    h.g(d0Var.d().H.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new in.swiggy.android.dash.timeline.list.viewModel.a(d0Var, i10)).setStartDelay(300L).setDuration(500L).start();
                } else if (p0Var instanceof l) {
                    l lVar = (l) p0Var;
                    d0Var.j(lVar.f66883a, lVar.b, lVar.f66884c);
                } else if (p0Var instanceof k) {
                    k kVar = (k) p0Var;
                    d0Var.i(kVar.f66879a, kVar.b, kVar.f66880c);
                } else if (p0Var instanceof p) {
                    ((PopupWindow) d0Var.I.getF87262a()).dismiss();
                } else if (p0Var instanceof a0) {
                    d0Var.m(((a0) p0Var).f66850a);
                } else {
                    int i11 = 8;
                    if (p0Var instanceof b0) {
                        boolean z2 = ((b0) p0Var).f66853a;
                        j0 j0Var = d0Var.d().U;
                        j0Var.getClass();
                        LinearLayout linearLayout = j0Var.F;
                        linearLayout.getClass();
                        DlsIcon dlsIcon = j0Var.G;
                        dlsIcon.getClass();
                        AppCompatImageView appCompatImageView = j0Var.H;
                        appCompatImageView.getClass();
                        TrackOrderFragmentV4 trackOrderFragmentV7 = d0Var.f67151c;
                        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV7.u1();
                        if (z2) {
                            linearLayout.setBackgroundResource(i.transparent_icon_circle);
                            dlsIcon.setIconTint(IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                        } else {
                            linearLayout.setBackgroundResource(in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid);
                            dlsIcon.setIconTint(IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                        }
                        boolean z3 = !z2;
                        FragmentActivity activity6 = trackOrderFragmentV7.getActivity();
                        Window window2 = activity6 != null ? activity6.getWindow() : null;
                        View decorView2 = window2 != null ? window2.getDecorView() : null;
                        if (window2 != null && decorView2 != null) {
                            androidx.appcompat.app.v vVar3 = new androidx.appcompat.app.v(decorView2);
                            int i12 = Build.VERSION.SDK_INT;
                            if (i12 >= 35) {
                                m2Var = new o2(window2, vVar3);
                            } else if (i12 >= 30) {
                                m2Var = new n2(window2, vVar3);
                            } else {
                                m2Var = i12 >= 26 ? new m2(window2, vVar3) : new l2(window2, vVar3);
                            }
                            m2Var.B();
                            m2Var.Z(z3);
                        }
                        String str2 = z2 ? (String) pVar.n2.getValue() : (String) pVar.m2.getValue();
                        if (str2 != null) {
                            if (str2.length() <= 0) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                Object obj2 = d0Var.f67153e.get();
                                obj2.getClass();
                                in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, z2 ? i.transparent_icon_circle : in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid, false, null, false, 30).a(str2, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(i11));
                            }
                        }
                    } else if (p0Var instanceof l0) {
                        in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar = ((l0) p0Var).f66885a;
                        if (!bVar.f66674a.isEmpty()) {
                            TrackOrderFragmentV4 trackOrderFragmentV8 = d0Var.f67151c;
                            v vVar4 = new v(i6, d0Var, bVar);
                            trackOrderFragmentV8.getClass();
                            Context context = trackOrderFragmentV8.getF30397e();
                            if (context != null) {
                                vVar4.invoke(context);
                            }
                        }
                    } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.j0) {
                        d0Var.d().E.setVisibility(0);
                    } else if (p0Var instanceof o) {
                        d0Var.d().E.setVisibility(8);
                    } else if (p0Var instanceof i0) {
                        String str3 = ((i0) p0Var).f66873a;
                        str3.getClass();
                        androidx.compose.runtime.internal.b bVar2 = d0Var.d().J;
                        bVar2.getClass();
                        if (bVar2.m()) {
                            viewInflate = (View) bVar2.f6553c;
                        } else {
                            ViewStub viewStub = (ViewStub) bVar2.f6552a;
                            viewInflate = viewStub != null ? viewStub.inflate() : null;
                        }
                        if (viewInflate != null) {
                            z zVar = (z) bVar2.b;
                            zVar.getClass();
                            in.swiggy.android.track.databinding.i0 i0Var = (in.swiggy.android.track.databinding.i0) zVar;
                            if (str3.length() > 0) {
                                in.swiggy.android.commons.utils.contextservice.c cVar = d0Var.f67152d;
                                String strI = in.swiggy.android.commons.utils.contextservice.c.i(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), -1, 224, cVar, null, str3, false, false);
                                Object obj3 = d0Var.f67153e.get();
                                obj3.getClass();
                                g gVarC = in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj3, i.ic_track_v4_map_placeholder, false, null, false, 30);
                                AppCompatImageView appCompatImageView2 = i0Var.w;
                                appCompatImageView2.getClass();
                                gVarC.a(strI, appCompatImageView2, new in.swiggy.android.mxn.feature.floatingwidget.view.a(i11));
                            }
                            viewInflate.setVisibility(0);
                        }
                    } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.n) {
                        androidx.compose.runtime.internal.b bVar3 = d0Var.d().J;
                        bVar3.getClass();
                        if (bVar3.m()) {
                            View view = (View) bVar3.f6553c;
                            view.getClass();
                            view.setVisibility(8);
                        }
                    } else {
                        float f2 = 0.3f;
                        if (p0Var instanceof q) {
                            q qVar = (q) p0Var;
                            com.google.android.material.bottomsheet.e eVar = qVar.f66893a;
                            boolean z4 = qVar.b;
                            dagger.a aVar3 = d0Var.f67160l;
                            TrackOrderFragmentV4 trackOrderFragmentV9 = d0Var.f67151c;
                            if (d0Var.o == null) {
                                v vVar5 = new v(i4, d0Var, eVar);
                                trackOrderFragmentV9.getClass();
                                Context context2 = trackOrderFragmentV9.getF30397e();
                                if (context2 != null) {
                                    vVar5.invoke(context2);
                                }
                            }
                            int iC = (int) (((in.swiggy.android.commons.utils.contextservice.b) d0Var.f67152d).b.c() * 0.3f);
                            BottomSheetBehavior bottomSheetBehavior = d0Var.o;
                            if (bottomSheetBehavior != null) {
                                bottomSheetBehavior.G(com.google.android.play.core.splitinstall.o.f22832f);
                            }
                            BottomSheetBehavior bottomSheetBehavior2 = d0Var.o;
                            if (bottomSheetBehavior2 != null) {
                                bottomSheetBehavior2.F(false);
                            }
                            if (!z4 || ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV9.u1()).D4()) {
                                BottomSheetBehavior bottomSheetBehavior3 = d0Var.o;
                                if (bottomSheetBehavior3 != null) {
                                    bottomSheetBehavior3.I(iC);
                                }
                                BottomSheetBehavior bottomSheetBehavior4 = d0Var.o;
                                if (bottomSheetBehavior4 != null) {
                                    bottomSheetBehavior4.L(6);
                                }
                            } else {
                                if (((Boolean) d0Var.x.getF87262a()).booleanValue()) {
                                    int iD = ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar3.get())).d();
                                    int height = d0Var.d().T.getHeight();
                                    if (iD > height) {
                                        iD = height;
                                    }
                                    BottomSheetBehavior bottomSheetBehavior5 = d0Var.o;
                                    if (bottomSheetBehavior5 != null) {
                                        bottomSheetBehavior5.I(iD);
                                    }
                                } else {
                                    BottomSheetBehavior bottomSheetBehavior6 = d0Var.o;
                                    if (bottomSheetBehavior6 != null) {
                                        bottomSheetBehavior6.I(((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar3.get())).d());
                                    }
                                }
                                BottomSheetBehavior bottomSheetBehavior7 = d0Var.o;
                                if (bottomSheetBehavior7 != null) {
                                    bottomSheetBehavior7.L(4);
                                }
                                BottomSheetBehavior bottomSheetBehavior8 = d0Var.o;
                                if (bottomSheetBehavior8 != null) {
                                    bottomSheetBehavior8.F(true);
                                }
                            }
                            y yVar = d0Var.y;
                            if (yVar != null) {
                                d0Var.d().y.getViewTreeObserver().removeOnGlobalLayoutListener(yVar);
                            }
                            ?? r0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: in.swiggy.android.track.v4.service.y
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    int[] iArr = new int[2];
                                    d0 d0Var2 = d0Var;
                                    d0Var2.d().y.getLocationOnScreen(iArr);
                                    int height2 = (d0Var2.d().S.getHeight() - d0Var2.d().y.getHeight()) - iArr[1];
                                    int iN = d0Var2.f().n(in.swiggy.android.track.h.track_map_curtain_height_offset);
                                    if (height2 <= 0) {
                                        height2 = 0;
                                    }
                                    View view2 = d0Var2.d().G;
                                    view2.getClass();
                                    in.swiggy.android.instamart_widgets.di.b.X(view2, height2 + iN);
                                }
                            };
                            d0Var.d().y.getViewTreeObserver().addOnGlobalLayoutListener(r0);
                            d0Var.y = r0;
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.z) {
                            TrackMapHeight trackMapHeight = ((in.swiggy.android.track.v4.navigation.z) p0Var).f66911a;
                            trackMapHeight.getClass();
                            int height2 = d0Var.d().T.getHeight();
                            int i13 = in.swiggy.android.track.v4.service.e.f67162a[trackMapHeight.ordinal()];
                            if (i13 == 1) {
                                f2 = com.google.android.play.core.splitinstall.o.f22831e;
                            } else if (i13 == 2 || i13 == 3) {
                                f2 = com.google.android.play.core.splitinstall.o.f22832f;
                            } else if (i13 != 4) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            int i14 = (int) (height2 * f2);
                            BottomSheetBehavior bottomSheetBehavior9 = d0Var.o;
                            if (bottomSheetBehavior9 != null) {
                                bottomSheetBehavior9.I(i14);
                            }
                            BottomSheetBehavior bottomSheetBehavior10 = d0Var.o;
                            if ((bottomSheetBehavior10 == null || bottomSheetBehavior10.F != 3) && bottomSheetBehavior10 != null) {
                                bottomSheetBehavior10.L(4);
                            }
                            BottomSheetBehavior bottomSheetBehavior11 = d0Var.o;
                            if (bottomSheetBehavior11 != null) {
                                bottomSheetBehavior11.F(true);
                            }
                            d0Var.d().I.y.setTranslationY(-i14);
                        } else if (p0Var instanceof f0) {
                            new j(d0Var.d().f10142e, new in.swiggy.dls.common_component_kit.model.l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(((f0) p0Var).f66864a);
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.e0) {
                            String str4 = ((in.swiggy.android.track.v4.navigation.e0) p0Var).f66862a;
                            str4.getClass();
                            in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str4, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 4000L, false, (in.swiggy.android.dls.a) null, 86);
                            View view2 = d0Var.d().f10142e;
                            view2.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, null, d0Var.d().f10142e.getResources().getDimension(in.swiggy.android.track.h.critical_comms_toast_bottom_margin), false, 4).c();
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.g) {
                            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar4 = ((in.swiggy.android.track.v4.navigation.g) p0Var).f66866a;
                            aVar4.getClass();
                            in.swiggy.android.track.v4.viewmodels.p pVar2 = (in.swiggy.android.track.v4.viewmodels.p) d0Var.f67151c.u1();
                            if (d0Var.A == null) {
                                androidx.compose.runtime.internal.b bVar4 = d0Var.d().w;
                                bVar4.getClass();
                                dagger.a aVar5 = d0Var.r;
                                if (aVar5 == null) {
                                    Intrinsics.l("overlayUseCase");
                                    throw null;
                                }
                                Object obj4 = aVar5.get();
                                obj4.getClass();
                                in.swiggy.android.overlay.handler.b bVar5 = (in.swiggy.android.overlay.handler.b) obj4;
                                in.swiggy.android.cappingsdk.b bVar6 = d0Var.t;
                                if (bVar6 == null) {
                                    Intrinsics.l("frequencyCappingHelper");
                                    throw null;
                                }
                                d0Var.A = new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar4, pVar2, bVar5, bVar6, ViewModelKt.getViewModelScope(pVar2));
                            }
                            pVar2.E4();
                            in.swiggy.android.crosspollination.feature.bottommediasheet.g gVar2 = d0Var.A;
                            if (gVar2 != null) {
                                gVar2.d(aVar4);
                            }
                        } else if (p0Var instanceof u) {
                            d0Var.z3();
                        } else if (p0Var instanceof t) {
                            d0Var.y1();
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.i) {
                            in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar2 = ((in.swiggy.android.track.v4.navigation.i) p0Var).f66872a;
                            eVar2.getClass();
                            in.swiggy.android.track.v4.viewmodels.p pVar3 = (in.swiggy.android.track.v4.viewmodels.p) d0Var.f67151c.u1();
                            if (d0Var.B == null) {
                                androidx.compose.runtime.internal.b bVar7 = d0Var.d().M;
                                bVar7.getClass();
                                d0Var.B = new in.swiggy.android.web.intentChooser.a(bVar7, pVar3);
                            }
                            pVar3.E4();
                            in.swiggy.android.web.intentChooser.a aVar6 = d0Var.B;
                            if (aVar6 != null) {
                                if (eVar2.f() >= 0) {
                                    System.currentTimeMillis();
                                }
                                in.swiggy.android.track.v4.viewmodels.p pVar4 = (in.swiggy.android.track.v4.viewmodels.p) aVar6.f68555c;
                                pVar4.getClass();
                                if (pVar4.Y2 == null) {
                                    Object obj5 = pVar4.d4().get();
                                    obj5.getClass();
                                    SharedPreferences sharedPreferences = (SharedPreferences) obj5;
                                    dagger.a aVar7 = pVar4.C;
                                    if (aVar7 == null) {
                                        Intrinsics.l("dlsImageUrlBuilder");
                                        throw null;
                                    }
                                    Object obj6 = aVar7.get();
                                    obj6.getClass();
                                    in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj6;
                                    dagger.a aVar8 = pVar4.D;
                                    if (aVar8 == null) {
                                        Intrinsics.l("dlsImageLoader");
                                        throw null;
                                    }
                                    Object obj7 = aVar8.get();
                                    obj7.getClass();
                                    in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) obj7;
                                    in.swiggy.android.track.v4.viewmodels.m mVar = new in.swiggy.android.track.v4.viewmodels.m(pVar4, objArr3 == true ? 1 : 0);
                                    dagger.a aVar9 = pVar4.E;
                                    if (aVar9 == null) {
                                        Intrinsics.l("engagementUseCase");
                                        throw null;
                                    }
                                    Object obj8 = aVar9.get();
                                    obj8.getClass();
                                    pVar4.Y2 = new in.swiggy.android.crosspollination.feature.productexpiryalert.b(pVar4, sharedPreferences, jVar, iVar, mVar, (in.swiggy.android.tejas.feature.crosspollination.usecase.c) obj8, ViewModelKt.getViewModelScope(pVar4), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b(pVar4.j4(), objArr2 == true ? 1 : 0));
                                }
                                in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar8 = pVar4.Y2;
                                in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVarB = bVar8 != null ? bVar8.b(eVar2) : null;
                                aVarB.getClass();
                                pVar4.Z2.f(aVarB);
                                ViewStub viewStub2 = (ViewStub) ((androidx.compose.runtime.internal.b) aVar6.b).f6552a;
                                if (viewStub2 != null) {
                                    viewStub2.setVisibility(0);
                                }
                            }
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.h) {
                            d0Var.b(((in.swiggy.android.track.v4.navigation.h) p0Var).f66869a);
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.w) {
                            d0Var.S();
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.v) {
                            d0Var.Y2();
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.d0) {
                            in.swiggy.android.track.v4.navigation.d0 d0Var2 = (in.swiggy.android.track.v4.navigation.d0) p0Var;
                            d0Var.o(d0Var2.f66859a, d0Var2.b);
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.j) {
                            TrackOrderFragmentV4 trackOrderFragmentV10 = d0Var.f67151c;
                            trackOrderFragmentV10.getClass();
                            FragmentActivity activity7 = trackOrderFragmentV10.getActivity();
                            if (activity7 != null) {
                                dagger.a aVar10 = d0Var.s;
                                if (aVar10 == null) {
                                    Intrinsics.l("navigationContext");
                                    throw null;
                                }
                                ((in.swiggy.android.navigation.a) aVar10.get()).b(activity7, true);
                            }
                        } else if (p0Var instanceof h0) {
                            TrackOrderFragmentV4 trackOrderFragmentV11 = d0Var.f67151c;
                            r rVar = in.swiggy.android.commons.utils.t.f32023a;
                            String value = ((IFeatureFlags) d0Var.e().get()).getValue("im_rating_config");
                            if (value == null) {
                                value = "{\"track_delay\":5,\"eligible_orders_interval\":5,\"title\":\"Like Instamart?\",\"subtitle\":\"Mind giving us some feedback!\"}";
                            }
                            if (StringsKt.T(value)) {
                                objB = null;
                            } else {
                                try {
                                    r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                    rVar2.getClass();
                                    objB = rVar2.b(value, in.swiggy.android.apputils.k.Companion.serializer());
                                } catch (Throwable th) {
                                    w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                                    objB = null;
                                }
                            }
                            in.swiggy.android.apputils.k kVar2 = (in.swiggy.android.apputils.k) objB;
                            if (kVar2 == null) {
                                kVar2 = new in.swiggy.android.apputils.k();
                            }
                            Object obj9 = d0Var.f67157i.get();
                            obj9.getClass();
                            in.swiggy.android.analytics.newrelic.b bVar9 = (in.swiggy.android.analytics.newrelic.b) obj9;
                            bVar9.a("im_custom_rating_popup_shown", kotlin.collections.p0.e(new Pair("im_custom_rating_popup_shown", Boolean.TRUE)));
                            String str5 = kVar2.f30340c;
                            String str6 = kVar2.f30341d;
                            String string5 = trackOrderFragmentV11.getString(in.swiggy.android.overlays.h.im_rating_popup_cta_yes);
                            string5.getClass();
                            String string6 = trackOrderFragmentV11.getString(in.swiggy.android.overlays.h.im_rating_popup_cta_no);
                            string6.getClass();
                            in.swiggy.android.track.v4.service.z zVar2 = new in.swiggy.android.track.v4.service.z(objArr == true ? 1 : 0, d0Var, bVar9);
                            in.swiggy.android.track.v4.service.z zVar3 = new in.swiggy.android.track.v4.service.z(i5, d0Var, bVar9);
                            str5.getClass();
                            str6.getClass();
                            AppRatingDialog appRatingDialog = new AppRatingDialog();
                            appRatingDialog.N = zVar2;
                            appRatingDialog.O = zVar3;
                            Bundle bundleG = a1.g("arg_title", str5, "arg_subtitle", str6);
                            bundleG.putString("arg_yes_text", string5);
                            bundleG.putString("arg_no_text", string6);
                            appRatingDialog.setArguments(bundleG);
                            in.swiggy.android.dodineoutwidgets.di.a.M(appRatingDialog, trackOrderFragmentV11.getChildFragmentManager(), "app_rating_dialog", false);
                        } else if (p0Var instanceof n0) {
                            n0 n0Var = (n0) p0Var;
                            in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = n0Var.f66890a;
                            utils.b bVar10 = n0Var.b;
                            fVar.getClass();
                            TrackOrderFragmentV4 trackOrderFragmentV12 = d0Var.f67151c;
                            ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV12.u1()).E4();
                            FragmentActivity activity8 = trackOrderFragmentV12.getActivity();
                            if (activity8 != null) {
                                in.swiggy.android.dynamicwidget.a aVar11 = (in.swiggy.android.dynamicwidget.a) d0Var.f67156h.get();
                                FragmentManager supportFragmentManager = activity8.getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                in.swiggy.android.fragments.p004dynamicwidget.i iVarA = in.swiggy.android.fragments.p004dynamicwidget.l.a(fVar, bVar10);
                                aVar11.getClass();
                                in.swiggy.android.dynamicwidget.a.a(supportFragmentManager, iVarA);
                            }
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.r) {
                            boolean z5 = ((in.swiggy.android.track.v4.navigation.r) p0Var).f66895a;
                            ObservableBoolean observableBoolean = d0Var.z;
                            TrackOrderFragmentV4 trackOrderFragmentV13 = d0Var.f67151c;
                            if (z5) {
                                if (!((in.swiggy.android.track.databinding.h) trackOrderFragmentV13.t1()).D.m()) {
                                    ((in.swiggy.android.track.databinding.h) trackOrderFragmentV13.t1()).D.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.track.v4.service.t
                                        @Override // android.view.ViewStub.OnInflateListener
                                        public final void onInflate(ViewStub viewStub3, View view3) {
                                            TrackOrderFragmentV4 trackOrderFragmentV14 = d0Var.f67151c;
                                            androidx.databinding.z zVar4 = (androidx.databinding.z) ((in.swiggy.android.track.databinding.h) trackOrderFragmentV14.t1()).D.b;
                                            if (zVar4 instanceof in.swiggy.android.track.databinding.j) {
                                                in.swiggy.android.track.databinding.j jVar2 = (in.swiggy.android.track.databinding.j) zVar4;
                                                jVar2.N(89, ((in.swiggy.android.track.v4.viewmodels.crosssell.a) ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV14.u1()).e2.getF87262a()).f67488i);
                                                jVar2.N(54, ((in.swiggy.android.track.v4.viewmodels.crosssell.a) ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV14.u1()).e2.getF87262a()).f67489j);
                                                jVar2.J(trackOrderFragmentV14.getViewLifecycleOwner());
                                            }
                                        }
                                    });
                                }
                                ViewStub viewStub3 = (ViewStub) ((in.swiggy.android.track.databinding.h) trackOrderFragmentV13.t1()).D.f6552a;
                                if (viewStub3 != null) {
                                    viewStub3.setVisibility(0);
                                }
                                observableBoolean.f(z5);
                                observableBoolean.b();
                                d0Var.s(true);
                            } else if (((in.swiggy.android.track.databinding.h) trackOrderFragmentV13.t1()).D.m()) {
                                ViewStub viewStub4 = (ViewStub) ((in.swiggy.android.track.databinding.h) trackOrderFragmentV13.t1()).D.f6552a;
                                if (viewStub4 != null) {
                                    viewStub4.setVisibility(8);
                                }
                                observableBoolean.f(z5);
                                observableBoolean.b();
                                d0Var.s(false);
                            }
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.s) {
                            boolean z6 = ((in.swiggy.android.track.v4.navigation.s) p0Var).f66897a;
                            FragmentManager childFragmentManager = d0Var.f67151c.getChildFragmentManager();
                            childFragmentManager.getClass();
                            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("LocationChangeFragment");
                            ObservableBoolean observableBoolean2 = d0Var.z;
                            observableBoolean2.f(false);
                            observableBoolean2.b();
                            if (fragmentFindFragmentByTag == null && z6) {
                                Object obj10 = d0Var.f67157i.get();
                                obj10.getClass();
                                in.swiggy.android.analytics.newrelic.b bVar11 = (in.swiggy.android.analytics.newrelic.b) obj10;
                                in.swiggy.android.analytics.interfaces.a aVar12 = d0Var.f67154f;
                                ((in.swiggy.android.dagger.b) d0Var.f67159k.get()).getClass();
                                AppType appType = AppType.Swiggy;
                                dagger.a aVar13 = d0Var.v;
                                if (aVar13 == null) {
                                    Intrinsics.l("pageSkeletonDataManager");
                                    throw null;
                                }
                                LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar11, aVar12, appType, null, in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY, ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar13.get())).u(), d0Var.f67150a.b == TrackOrderType.INSTAMART, 136);
                                locationChangeFragmentS.W = new in.swiggy.android.track.v4.service.w(d0Var, i10);
                                locationChangeFragmentS.V = new in.swiggy.android.track.v4.service.b(locationChangeFragmentS, i4);
                                in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, childFragmentManager, "LocationChangeFragment", false);
                            } else if (fragmentFindFragmentByTag != null && !z6) {
                                LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                                if (locationChangeFragment != null) {
                                    locationChangeFragment.dismissAllowingStateLoss();
                                }
                            }
                        } else if (p0Var instanceof x) {
                            d0Var.d().T.post(new Runnable() { // from class: in.swiggy.android.track.v4.service.u
                                @Override // java.lang.Runnable
                                public final void run() {
                                    d0 d0Var3 = d0Var;
                                    try {
                                        v0 adapter = d0Var3.d().N.getAdapter();
                                        if ((adapter != null ? adapter.e() : 0) > 0) {
                                            d0Var3.d().N.u0(0);
                                        }
                                    } catch (Exception e3) {
                                        in.swiggy.android.commons.utils.w.l("TrackV4BindingService", e3);
                                    }
                                }
                            });
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.y) {
                            int i15 = ((in.swiggy.android.track.v4.navigation.y) p0Var).f66909a;
                            if (i15 >= 0) {
                                d0Var.d().T.post(new androidx.camera.camera2.internal.m(d0Var, i15, 10));
                            }
                        } else if (p0Var instanceof g0) {
                            d0Var.p(((g0) p0Var).f66867a);
                        } else if (p0Var instanceof m0) {
                            m0 m0Var = (m0) p0Var;
                            d0Var.q(m0Var.f66888a, m0Var.b);
                        } else if (p0Var instanceof k0) {
                            d0Var.d().K.setVisibility(0);
                        } else if (p0Var instanceof d1) {
                            ArrayList arrayList = ((d1) p0Var).f66860a;
                            ArrayList arrayList2 = sVar.O;
                            if (!arrayList.isEmpty()) {
                                arrayList2.clear();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((LatLng) it.next());
                                }
                            }
                        } else if (p0Var instanceof b1) {
                            sVar.k(((b1) p0Var).f66854a);
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.a1) {
                            final MapSourceDestinationPolylineType mapSourceDestinationPolylineType = ((in.swiggy.android.track.v4.navigation.a1) p0Var).f66851a;
                            mapSourceDestinationPolylineType.getClass();
                            if (sVar.h()) {
                                com.google.android.gms.maps.model.e eVar3 = sVar.n;
                                LatLng latLngA = eVar3 != null ? eVar3.a() : null;
                                com.google.android.gms.maps.model.e eVar4 = sVar.f67298m;
                                LatLng latLngA2 = eVar4 != null ? eVar4.a() : null;
                                Function2 function2 = new Function2() { // from class: in.swiggy.android.track.v4.service.o
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj11, Object obj12) {
                                        LatLng latLng = (LatLng) obj11;
                                        LatLng latLng2 = (LatLng) obj12;
                                        latLng.getClass();
                                        latLng2.getClass();
                                        in.swiggy.android.track.utils.b bVar12 = in.swiggy.android.track.utils.b.f66413a;
                                        boolean z7 = false;
                                        if (mapSourceDestinationPolylineType == MapSourceDestinationPolylineType.TRICOLOR) {
                                            double dN = _COROUTINE.a.n(latLng2, latLng);
                                            if (dN < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                                dN += 360.0d;
                                            }
                                            boolean z8 = 60.0d <= dN && dN <= 120.0d;
                                            if (240.0d <= dN && dN <= 300.0d) {
                                                z7 = true;
                                            }
                                            z7 = !(z8 | z7);
                                        }
                                        boolean z9 = z7;
                                        s sVar2 = sVar;
                                        String str7 = sVar2.b;
                                        long j2 = (str7 == null || str7.length() == 0 || !str7.equals("launchedFromPayment")) ? 300L : 3000L;
                                        if (sVar2.B == null && sVar2.D == null && sVar2.E == null) {
                                            LifecycleOwner viewLifecycleOwner = sVar2.f67289d.getViewLifecycleOwner();
                                            viewLifecycleOwner.getClass();
                                            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TrackMapHandlerService$showCurvedPolyline$1$1(sVar2, latLng, latLng2, z9, j2, null), 3);
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                if (latLngA != null && latLngA2 != null) {
                                    function2.invoke(latLngA, latLngA2);
                                }
                            }
                        } else if (p0Var instanceof x0) {
                            sVar.d();
                        } else if (p0Var instanceof c1) {
                            in.swiggy.android.track.v4.data.mapwidget.model.c cVar2 = ((c1) p0Var).f66857a;
                            cVar2.getClass();
                            if (sVar.h() && (aVar = cVar2.f66490d) != null) {
                                LatLng latLng = aVar.f66485c;
                                in.swiggy.android.track.v4.data.mapwidget.model.a aVar14 = cVar2.f66489c;
                            }
                        } else if (p0Var instanceof z0) {
                            com.google.android.gms.maps.model.g gVar3 = sVar.J;
                            if (gVar3 != null) {
                                gVar3.b();
                            }
                            sVar.K.clear();
                            sVar.H = null;
                        } else if (p0Var instanceof y0) {
                            sVar.d();
                            com.google.android.gms.maps.model.g gVar4 = sVar.J;
                            if (gVar4 != null) {
                                gVar4.b();
                            }
                            sVar.K.clear();
                            sVar.H = null;
                            com.google.android.gms.maps.model.e eVar5 = sVar.f67298m;
                            if (eVar5 != null) {
                                eVar5.c();
                            }
                            sVar.f67298m = null;
                            sVar.v = null;
                            sVar.w = null;
                            com.google.android.gms.maps.model.e eVar6 = sVar.n;
                            if (eVar6 != null) {
                                eVar6.c();
                            }
                            sVar.n = null;
                            sVar.x = null;
                            sVar.y = null;
                            com.google.android.gms.maps.model.e eVar7 = sVar.o;
                            if (eVar7 != null) {
                                eVar7.c();
                            }
                            sVar.o = null;
                            sVar.u = null;
                            Iterator it2 = sVar.s.iterator();
                            while (it2.hasNext()) {
                                ((com.google.android.gms.maps.model.e) it2.next()).c();
                            }
                            com.google.android.gms.maps.model.c cVar3 = sVar.p;
                            if (cVar3 != null) {
                                cVar3.a();
                            }
                            sVar.p = null;
                            sVar.N = new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                            sVar.L = null;
                            sVar.q = null;
                        } else if (p0Var instanceof g1) {
                            d0Var.r(((g1) p0Var).f66868a);
                        } else if (p0Var instanceof f1) {
                            float f3 = ((f1) p0Var).f66865a;
                            if (sVar.h()) {
                                sVar.V = f3;
                                if (!sVar.t && !sVar.g() && ((zF = sVar.f()) || f3 <= 0.8d)) {
                                    BottomSheetBehavior bottomSheetBehavior12 = sVar.X;
                                    int iA = bottomSheetBehavior12 != null ? bottomSheetBehavior12.A() : 0;
                                    int height3 = (int) (((((in.swiggy.android.track.databinding.h) sVar.f67289d.t1()).T.getHeight() - iA) * f3) + iA);
                                    if (zF && (numA = sVar.a()) != null) {
                                        height3 = numA.intValue();
                                    }
                                    sVar.S = height3;
                                    com.google.android.gms.maps.g gVar5 = sVar.f67297l;
                                    if (gVar5 != null) {
                                        int i16 = sVar.P;
                                        gVar5.q(i16, sVar.R + sVar.Q, i16, height3);
                                    }
                                    in.swiggy.android.track.v4.service.extension.maps.g.b(sVar, sVar.c(), false, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 8);
                                }
                            }
                        } else if (p0Var instanceof e1) {
                            TrackMapHeight trackMapHeight2 = ((e1) p0Var).f66863a;
                            trackMapHeight2.getClass();
                            if (sVar.h() && !sVar.g()) {
                                int height4 = ((in.swiggy.android.track.databinding.h) sVar.f67289d.t1()).T.getHeight();
                                int i17 = in.swiggy.android.track.v4.service.e.f67162a[trackMapHeight2.ordinal()];
                                if (i17 == 1) {
                                    f2 = com.google.android.play.core.splitinstall.o.f22831e;
                                } else if (i17 == 2 || i17 == 3) {
                                    f2 = com.google.android.play.core.splitinstall.o.f22832f;
                                } else if (i17 != 4) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                sVar.o((int) (height4 * f2));
                            }
                        } else if (p0Var instanceof w0) {
                            if (sVar.h() && (i2 = sVar.T) > 0 && (i3 = sVar.U) > 0) {
                                sVar.m(i2, i3, 0, false);
                            }
                        } else if (p0Var instanceof s0) {
                            ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar2.get())).o();
                        } else if (p0Var instanceof t0) {
                            in.swiggy.android.track.v4.service.interfaces.a aVar15 = (in.swiggy.android.track.v4.service.interfaces.a) aVar2.get();
                            t0 t0Var = (t0) p0Var;
                            TrackDisplayState trackDisplayState = t0Var.f66900a;
                            boolean z7 = t0Var.b;
                            in.swiggy.android.track.v4.service.l lVar2 = (in.swiggy.android.track.v4.service.l) aVar15;
                            lVar2.getClass();
                            trackDisplayState.getClass();
                            lVar2.v(trackDisplayState, z7, true);
                        } else if (p0Var instanceof q0) {
                            ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar2.get())).k(((q0) p0Var).f66894a);
                        } else if (p0Var instanceof r0) {
                            ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar2.get())).n();
                        } else if (p0Var instanceof in.swiggy.android.track.v4.navigation.v0) {
                            ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar2.get())).x(((in.swiggy.android.track.v4.navigation.v0) p0Var).f66904a);
                        } else if (p0Var instanceof u0) {
                            ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar2.get())).w(((u0) p0Var).f66902a);
                        }
                    }
                }
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        ResponseBody responseBody;
        int i2 = this.f66098a;
        Object id = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                PermissionRequest permissionRequest = (PermissionRequest) obj2;
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                if (Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a) || (jVar instanceof in.swiggy.android.permission.h)) {
                    if (permissionRequest != null) {
                        permissionRequest.grant(permissionRequest.getResources());
                    }
                } else if (!(jVar instanceof in.swiggy.android.permission.f) && !(jVar instanceof in.swiggy.android.permission.i)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            case 1:
                return in.swiggy.android.tejas.feature.locationbased.f.a((in.swiggy.android.tejas.feature.locationbased.f) obj2, (in.swiggy.android.tejas.feature.locationbased.h) obj);
            case 2:
                return in.swiggy.android.tejas.feature.order.b.a((in.swiggy.android.tejas.feature.order.b) obj2, (in.swiggy.android.tejas.feature.order.model.network.serialized.c) obj);
            case 3:
                return in.swiggy.android.tejas.feature.orderdetails.a.a((in.swiggy.android.tejas.feature.orderdetails.a) obj2, (in.swiggy.android.tejas.feature.order.model.network.m) obj);
            case 4:
                return in.swiggy.android.tejas.feature.settings.repository.a.a((in.swiggy.android.tejas.feature.settings.repository.a) obj2, (Response) obj);
            case 5:
                return in.swiggy.android.tejas.feature.tracking.b.a((in.swiggy.android.tejas.feature.tracking.b) obj2, (in.swiggy.android.tejas.commons.api.models.a) obj);
            case 6:
                return in.swiggy.android.tejas.feature.tracking.cards.a.a((in.swiggy.android.tejas.feature.tracking.cards.a) obj2, (in.swiggy.android.tejas.commons.api.models.a) obj);
            case 7:
                return in.swiggy.android.tejas.im.product.a.a((in.swiggy.android.tejas.im.product.a) obj2, (FontName) obj);
            case 8:
                TrackAddressHalfCardFragment trackAddressHalfCardFragment = (TrackAddressHalfCardFragment) ((in.swiggy.android.track.addressUpdate.m) obj2).b;
                in.swiggy.android.track.addressUpdate.f fVar = (in.swiggy.android.track.addressUpdate.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.track.addressUpdate.e) {
                    trackAddressHalfCardFragment.v1().u.setValue(in.swiggy.android.composer.feature.poac.ui.event.b.f38124a);
                    trackAddressHalfCardFragment.setCancelable(false);
                } else if (fVar instanceof in.swiggy.android.track.addressUpdate.b) {
                    ((in.swiggy.android.track.addressUpdate.b) fVar).f66177a.getClass();
                    trackAddressHalfCardFragment.dismissAllowingStateLoss();
                } else if (fVar instanceof in.swiggy.android.track.addressUpdate.d) {
                    in.swiggy.android.track.addressUpdate.d dVar = (in.swiggy.android.track.addressUpdate.d) fVar;
                    String str = dVar.f66179a;
                    String string = dVar.b;
                    str.getClass();
                    in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar2 = AddressChangeDeclineBottomFragment.g2;
                    FragmentManager parentFragmentManager = trackAddressHalfCardFragment.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    if (string == null) {
                        string = trackAddressHalfCardFragment.getResources().getString(n.address_change_generic_message);
                        string.getClass();
                    } else {
                        if (string.length() == 0) {
                            string = null;
                        }
                        if (string == null) {
                            string = trackAddressHalfCardFragment.getResources().getString(n.address_change_generic_message);
                            string.getClass();
                        }
                    }
                    String str2 = string;
                    APIFailureCase aPIFailureCase = APIFailureCase.EDIT_API_FAILED;
                    Function1 aVar = trackAddressHalfCardFragment.V;
                    if (aVar == null) {
                        aVar = new in.swiggy.android.tejas.feature.tracking.a(9);
                    }
                    Function1 function2 = aVar;
                    Address addressU1 = trackAddressHalfCardFragment.u1();
                    id = addressU1 != null ? addressU1.getId() : null;
                    String str3 = trackAddressHalfCardFragment.Y;
                    fVar2.getClass();
                    in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.O(parentFragmentManager, str, str2, aPIFailureCase, function2, id, str3);
                } else {
                    if (!(fVar instanceof in.swiggy.android.track.addressUpdate.c)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    trackAddressHalfCardFragment.v1().u.setValue(new in.swiggy.android.composer.feature.poac.ui.event.d(((in.swiggy.android.track.addressUpdate.c) fVar).f66178a));
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.dls.compose.filterchip.dropdown.a aVar2 = (in.swiggy.android.dls.compose.filterchip.dropdown.a) obj2;
                if (((Throwable) obj) != null) {
                    aVar2.invoke(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 10:
                AddressChangeConfirmDialogFragment addressChangeConfirmDialogFragment = (AddressChangeConfirmDialogFragment) obj2;
                in.swiggy.android.track.addressUpdate.handlers.f fVar3 = (in.swiggy.android.track.addressUpdate.handlers.f) obj;
                int i3 = AddressChangeConfirmDialogFragment.A0;
                fVar3.getClass();
                if (fVar3.equals(in.swiggy.android.track.addressUpdate.handlers.f.f66204a)) {
                    addressChangeConfirmDialogFragment.dismiss();
                    return Unit.f87273a;
                }
                androidx.work.impl.model.p.j();
                return null;
            case 11:
                AddressChangeDeclineBottomFragment addressChangeDeclineBottomFragment = (AddressChangeDeclineBottomFragment) obj2;
                in.swiggy.android.track.addressUpdate.handlers.g gVar = (in.swiggy.android.track.addressUpdate.handlers.g) obj;
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar4 = AddressChangeDeclineBottomFragment.g2;
                gVar.getClass();
                if (gVar.equals(in.swiggy.android.track.addressUpdate.handlers.g.f66205a)) {
                    addressChangeDeclineBottomFragment.dismiss();
                } else if (gVar.equals(in.swiggy.android.track.addressUpdate.handlers.g.b)) {
                    String str4 = (String) addressChangeDeclineBottomFragment.a2.getValue(addressChangeDeclineBottomFragment, AddressChangeDeclineBottomFragment.h2[1]);
                    if (str4 != null && (function1 = addressChangeDeclineBottomFragment.e2) != null) {
                        function1.invoke(str4);
                    }
                    addressChangeDeclineBottomFragment.dismiss();
                } else {
                    if (!gVar.equals(in.swiggy.android.track.addressUpdate.handlers.g.f66206c)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    addressChangeDeclineBottomFragment.dismiss();
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.track.deliveryInstructions.c cVar = (in.swiggy.android.track.deliveryInstructions.c) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Address address = cVar.f66289h;
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar3 = cVar.f66294m;
                if (address != null) {
                    String str5 = cVar.f66287f;
                    in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f39206a;
                    if (str5 == null) {
                        str5 = "-";
                    }
                    aVar4.d(aVar4.f(9999, "delivery-instruction-screen", "delivery-instruction-D2R-click", str5, ""));
                    if (zBooleanValue) {
                        String strM3 = cVar.M3();
                        in.swiggy.android.analytics.interfaces.a aVar5 = aVar3.f39206a;
                        aVar5.d(aVar5.f(9999, "delivery-instruction-screen", "click-play-voice-instruction", "", strM3));
                        cVar.z.setValue(Boolean.TRUE);
                    } else {
                        cVar.B.setValue(Boolean.TRUE);
                    }
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.permission.j jVar2 = (in.swiggy.android.permission.j) obj;
                int i4 = EditReceiverDetailsFragment.C1;
                in.swiggy.android.track.editreceiverdetails.viewmodel.b bVar = (in.swiggy.android.track.editreceiverdetails.viewmodel.b) ((EditReceiverDetailsFragment) obj2).v1();
                jVar2.getClass();
                bVar.W3(jVar2);
                return Unit.f87273a;
            case 14:
                CTA cta = (CTA) obj;
                cta.getClass();
                in.swiggy.android.track.v4.navigation.a.b(((in.swiggy.android.track.mxncards.factories.a) obj2).B, cta.getLink(), cta.getCtaInfo(), 4);
                return Unit.f87273a;
            case 15:
                RatingHalfCardFragment ratingHalfCardFragment = (RatingHalfCardFragment) obj2;
                Integer num = (Integer) obj;
                if (num == null) {
                    int i5 = RatingHalfCardFragment.c2;
                    return Unit.f87273a;
                }
                in.swiggy.android.track.v4.service.d dVar2 = ratingHalfCardFragment.a2;
                if (dVar2 == null) {
                    Intrinsics.l("trackActivityService");
                    throw null;
                }
                EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                EdmRatingType edmRatingType = EdmRatingType.delivery;
                RatingSource ratingSource = RatingSource.TRACK;
                companion.getClass();
                EdmRatingType.Companion.a(edmRatingType, ratingSource);
                dVar2.a(edmRatingType, num.intValue(), null);
                ratingHalfCardFragment.dismiss();
                return Unit.f87273a;
            case 16:
                return a(obj);
            case 17:
                in.swiggy.android.referral.y yVar = (in.swiggy.android.referral.y) obj2;
                DismissType dismissType = (DismissType) obj;
                dismissType.getClass();
                ComposeView composeView = com.payu.otpparser.d.b;
                if (composeView != null) {
                    com.payu.otpparser.d.b = null;
                    composeView.post(new in.swiggy.android.imOverlay.ui.b(composeView, 26));
                }
                if (dismissType == DismissType.CTA_DISMISS) {
                    yVar.invoke();
                }
                return Unit.f87273a;
            case 18:
                Response response = (Response) obj;
                response.getClass();
                Object obj3 = ((m) obj2).f57184c;
                if (!response.isSuccessful()) {
                    response = null;
                }
                if (response != null && (responseBody = (ResponseBody) response.body()) != null) {
                    id = responseBody.getBodySource();
                }
                return (BufferedSource) id;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                RiveAnimationView riveAnimationView = (RiveAnimationView) obj2;
                ((Context) obj).getClass();
                riveAnimationView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return riveAnimationView;
            case 20:
                ((in.swiggy.android.widget.background.layout.compose.factory.d) obj2).y = ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 21:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                in.swiggy.android.widget.cart.crouton.compose.a aVar6 = ((in.swiggy.android.widget.cart.crouton.compose.f) obj2).f69149j;
                w0Var.b(((Number) aVar6.f69122i.d()).floatValue());
                w0Var.G(((Number) aVar6.f69123j.d()).floatValue());
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.z.a(b0Var);
                androidx.compose.ui.semantics.y.h(b0Var, ((in.swiggy.android.widget.compact.item.v2.compose.kit.j) obj2).A);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.widget.compose.kit.s sVar = (in.swiggy.android.widget.compose.kit.s) obj2;
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                float f2 = sVar.f69957c;
                w0Var2.o(f2);
                w0Var2.t(f2);
                w0Var2.F(sVar.b);
                return Unit.f87273a;
            case 24:
                TextView textView = (TextView) obj;
                textView.getClass();
                textView.setText((Spanned) obj2);
                return Unit.f87273a;
            case 25:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.y.h(b0Var2, ((in.swiggy.android.widget.discovery.card.compose.kit.t) obj2).f70486e);
                return Unit.f87273a;
            case 26:
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, ((in.swiggy.android.widget.discovery.card.compose.kit.l) obj2).f70444k);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.widget.dish.compose.kit.h0 h0Var = (in.swiggy.android.widget.dish.compose.kit.h0) obj2;
                com.airbnb.lottie.value.b bVar2 = (com.airbnb.lottie.value.b) obj;
                bVar2.getClass();
                CharSequence charSequence = (CharSequence) bVar2.f14588c;
                id = charSequence != null ? charSequence.toString() : null;
                if (id == null) {
                    id = "";
                }
                String str6 = (String) h0Var.f70901d.get(id);
                return str6 != null ? str6 : id;
            case 28:
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.y.h(b0Var4, ((in.swiggy.android.widget.explore.full.menu.compose.kit.e) obj2).f71377d);
                return Unit.f87273a;
            default:
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                androidx.compose.ui.semantics.y.h(b0Var5, ((in.swiggy.android.widget.explore.full.menu.v2.compose.kit.e) obj2).f71405d);
                return Unit.f87273a;
        }
    }
}
