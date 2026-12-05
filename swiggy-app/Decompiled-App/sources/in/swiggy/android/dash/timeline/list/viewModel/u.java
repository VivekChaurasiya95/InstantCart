package in.swiggy.android.dash.timeline.list.viewModel;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import androidx.compose.animation.core.j0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.timeline.model.AdditionalDetail;
import in.swiggy.android.tejas.feature.timeline.model.CartInfo;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.InstructionData;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends b {
    public final ObservableInt A0;
    public final ObservableField C0;
    public final TimelineState D;
    public final String E;
    public final Function1 F;
    public in.swiggy.android.dash.tracking.map.a G;
    public in.swiggy.android.dash.timeline.k H;
    public final ObservableBoolean I;
    public final ArrayList J;
    public final PolylineOptions K;
    public final PolylineOptions L;
    public final ArrayList M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableInt S;
    public final ObservableInt T;
    public final ObservableBoolean U;
    public final ObservableField V;
    public final ObservableField W;
    public final ObservableField X;
    public final ObservableField Y;
    public final ObservableInt Z;
    public final ObservableInt c0;
    public final ObservableField c1;
    public final double e1;
    public com.google.android.gms.maps.g g1;
    public final ObservableField p0;
    public final in.swiggy.android.commonsui.ui.arch.c p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(TimelineState timelineState, String str, Function1 function1, Function1 function2) {
        super(timelineState, function2);
        timelineState.getClass();
        this.D = timelineState;
        this.E = str;
        this.F = function1;
        this.I = new ObservableBoolean(false);
        this.J = new ArrayList();
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.b = 6.5f;
        this.K = polylineOptions;
        PolylineOptions polylineOptions2 = new PolylineOptions();
        polylineOptions2.b = 6.5f;
        this.L = polylineOptions2;
        this.M = a0.l(new Dash(15.0f), new Gap(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.N = a0.l(new Dash(12.0f), new Gap(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ObservableField();
        this.R = new ObservableField();
        this.S = new ObservableInt(8);
        this.T = new ObservableInt(8);
        this.U = new ObservableBoolean(false);
        this.V = new ObservableField();
        this.W = new ObservableField();
        this.X = new ObservableField();
        this.Y = new ObservableField();
        this.Z = new ObservableInt(8);
        this.c0 = new ObservableInt();
        this.p0 = new ObservableField();
        this.A0 = new ObservableInt(8);
        this.C0 = new ObservableField();
        this.c1 = new ObservableField();
        this.e1 = 0.3d;
        this.p1 = new in.swiggy.android.commonsui.ui.arch.c(this, 26);
    }

    public static ArrayList f(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        ArrayList arrayList = new ArrayList();
        for (double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE; d2 <= 1.0d; d2 += 0.001d) {
            double d3 = 1.0d - d2;
            double d4 = d3 * d3;
            double d5 = d3 * 2.0d * d2;
            double d6 = (latLng3.f21233a * d5) + (latLng2.f21233a * d4);
            double d7 = d2 * d2;
            arrayList.add(new LatLng((latLng.f21233a * d7) + d6, (d7 * latLng.b) + (d5 * latLng3.b) + (d4 * latLng2.b)));
        }
        return arrayList;
    }

    public static MarkerOptions h(Bitmap bitmap, DashLocation dashLocation) {
        MarkerOptions markerOptions = new MarkerOptions();
        if (bitmap != null) {
            markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmap);
        }
        markerOptions.f21236a = dashLocation.c();
        markerOptions.a(0.86f);
        return markerOptions;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x04c9  */
    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        MetaInfo meta;
        ItemInfo itemInfo;
        List itemList;
        MetaInfo meta2;
        CartInfo cartInfo;
        List<Image> images;
        MetaInfo meta3;
        CartInfo cartInfo2;
        List images2;
        MetaInfo meta4;
        List images3;
        Image image;
        List images4;
        MetaInfo meta5;
        MetaInfo meta6;
        MetaInfo meta7;
        InstructionData instructionData;
        MetaInfo meta8;
        ItemInfo itemInfo2;
        List itemList2;
        MetaInfo meta9;
        ItemInfo itemInfo3;
        List itemList3;
        DashLocation location;
        Double longitude;
        DashLocation location2;
        Double latitude;
        DashLocation location3;
        DashLocation location4;
        DeInfo deInfo;
        Integer eta;
        DeInfo deInfo2;
        u uVar = this;
        super.d(aVar);
        uVar.K.f21267c = uVar.c().a(in.swiggy.android.commonsui.ui.f.blackGrape100);
        uVar.L.f21267c = uVar.c().a(in.swiggy.android.commonsui.ui.f.shadowBlack30);
        if (uVar.v.b == 0) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.f87429a = com.google.android.play.core.splitinstall.o.z(uVar.x, 0);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            ref$ObjectRef3.f87429a = com.google.android.play.core.splitinstall.o.z(uVar.x, 1);
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
            TimelineState timelineState = uVar.x;
            ref$ObjectRef.f87429a = (timelineState == null || (deInfo2 = timelineState.getDeInfo()) == null) ? null : deInfo2.getLocation();
            Destination destination = (Destination) ref$ObjectRef2.f87429a;
            if (destination != null && (location4 = destination.getLocation()) != null) {
                TimelineState timelineState2 = uVar.x;
                String strValueOf = (timelineState2 == null || (deInfo = timelineState2.getDeInfo()) == null || (eta = deInfo.getEta()) == null) ? null : String.valueOf(eta.intValue());
                String strConcat = (strValueOf == null || strValueOf.length() == 0) ? null : strValueOf.concat(" mins");
                Destination destination2 = (Destination) ref$ObjectRef2.f87429a;
                String tag = destination2 != null ? destination2.getTag() : null;
                if (tag != null) {
                    ref$ObjectRef5.f87429a = h(uVar.g().c(uVar.g().f(tag), strConcat), location4);
                } else {
                    ref$ObjectRef5.f87429a = h(uVar.g().b(uVar.i(Destination.TYPE_STORE, Destination.TYPE_STORE), strConcat), location4);
                }
            }
            Destination destination3 = (Destination) ref$ObjectRef3.f87429a;
            if (destination3 != null && (location3 = destination3.getLocation()) != null) {
                Destination destination4 = (Destination) ref$ObjectRef3.f87429a;
                String tag2 = destination4 != null ? destination4.getTag() : null;
                if (tag2 != null) {
                    ref$ObjectRef6.f87429a = h(uVar.g().f(tag2), location3);
                } else {
                    ref$ObjectRef6.f87429a = h(uVar.g().d(uVar.i(Destination.TYPE_CUSTOMER, ((Destination) ref$ObjectRef3.f87429a).getAnnotation()), null), location3);
                }
            }
            if (((DashLocation) ref$ObjectRef.f87429a) != null) {
                Bitmap bitmapD = uVar.g().d(in.swiggy.android.commonsui.ui.h.scooter_pin, null);
                if (bitmapD != null) {
                    Matrix matrix = new Matrix();
                    Double latitude2 = ((DashLocation) ref$ObjectRef.f87429a).getLatitude();
                    double dDoubleValue = latitude2 != null ? latitude2.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    Double longitude2 = ((DashLocation) ref$ObjectRef.f87429a).getLongitude();
                    LatLng latLng = new LatLng(dDoubleValue, longitude2 != null ? longitude2.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    Destination destination5 = (Destination) ref$ObjectRef3.f87429a;
                    double dDoubleValue2 = (destination5 == null || (location2 = destination5.getLocation()) == null || (latitude = location2.getLatitude()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : latitude.doubleValue();
                    Destination destination6 = (Destination) ref$ObjectRef3.f87429a;
                    matrix.postRotate(b0.t(latLng, new LatLng(dDoubleValue2, (destination6 == null || (location = destination6.getLocation()) == null || (longitude = location.getLongitude()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : longitude.doubleValue())));
                    bitmapD = Bitmap.createBitmap(bitmapD, 0, 0, bitmapD.getWidth(), bitmapD.getHeight(), matrix, true);
                }
                MarkerOptions markerOptions = new MarkerOptions();
                if (bitmapD != null) {
                    markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmapD);
                }
                markerOptions.f21236a = ((DashLocation) ref$ObjectRef.f87429a).c();
                markerOptions.a(0.5f);
                ref$ObjectRef4.f87429a = markerOptions;
            }
            uVar.J.clear();
            Object obj = ref$ObjectRef5.f87429a;
            Object obj2 = ref$ObjectRef6.f87429a;
            int i2 = 8;
            if (obj != null && obj2 != null) {
                MarkerOptions markerOptions2 = (MarkerOptions) obj;
                MarkerOptions markerOptions3 = (MarkerOptions) obj2;
                Object obj3 = ref$ObjectRef4.f87429a;
                uVar = this;
                com.facebook.appevents.j.z(obj3, obj3 != null, new t(ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef, this, ref$ObjectRef5, markerOptions2, ref$ObjectRef6, markerOptions3), new in.swiggy.android.composer.feature.referral.ui.t(i2, uVar, markerOptions3, markerOptions2));
            }
            uVar.I.f(true);
            Destination destinationZ = com.google.android.play.core.splitinstall.o.z(uVar.x, 0);
            Destination destinationZ2 = com.google.android.play.core.splitinstall.o.z(uVar.x, 1);
            uVar.Q.f(com.google.android.play.core.splitinstall.o.G(destinationZ));
            uVar.R.f(com.google.android.play.core.splitinstall.o.G(destinationZ2));
            String tag3 = destinationZ != null ? destinationZ.getTag() : null;
            ObservableInt observableInt = uVar.S;
            if (tag3 != null) {
                observableInt.f(0);
                uVar.V.f(destinationZ.getTag());
            } else {
                observableInt.f(8);
            }
            String tag4 = destinationZ2 != null ? destinationZ2.getTag() : null;
            ObservableBoolean observableBoolean = uVar.U;
            ObservableInt observableInt2 = uVar.T;
            if (tag4 != null) {
                uVar.W.f(destinationZ2.getTag());
                observableInt2.f(0);
                observableBoolean.f(true);
            } else {
                observableInt2.f(8);
                observableBoolean.f(false);
            }
            boolean zE = Intrinsics.e(uVar.E, "map_type_store");
            TimelineState timelineState3 = uVar.x;
            ObservableField observableField = uVar.X;
            if (zE) {
                int size = (timelineState3 == null || (meta9 = timelineState3.getMeta()) == null || (itemInfo3 = meta9.getItemInfo()) == null || (itemList3 = itemInfo3.getItemList()) == null) ? 0 : itemList3.size();
                String string = size > 1 ? uVar.c().getString(in.swiggy.android.dash.l.timeline_item_count_plural) : uVar.c().getString(in.swiggy.android.dash.l.timeline_item_count_singular);
                TimelineState timelineState4 = uVar.x;
                String str = "";
                if (timelineState4 != null && (meta8 = timelineState4.getMeta()) != null && (itemInfo2 = meta8.getItemInfo()) != null && (itemList2 = itemInfo2.getItemList()) != null) {
                    Iterator it = itemList2.iterator();
                    while (it.hasNext()) {
                        str = ((Object) str) + " " + ((DashItem) it.next()).getName() + ", ";
                    }
                }
                observableField.f(size + " " + string + "  ·  " + ((Object) StringsKt.p0(str, ", ")));
            } else if (timelineState3 != null && (meta = timelineState3.getMeta()) != null && (itemInfo = meta.getItemInfo()) != null && (itemList = itemInfo.getItemList()) != null) {
                Iterator it2 = itemList.iterator();
                while (it2.hasNext()) {
                    observableField.f(((DashItem) it2.next()).getType());
                }
            }
            TimelineState timelineState5 = uVar.x;
            SpannableString spannableStringY = com.payu.crashlogger.e.y((timelineState5 == null || (meta7 = timelineState5.getMeta()) == null || (instructionData = meta7.getInstructionData()) == null) ? null : instructionData.getSpans(), uVar.c().a(in.swiggy.android.commonsui.ui.f.blackGrape90), uVar.b());
            int length = spannableStringY.length();
            ObservableInt observableInt3 = uVar.Z;
            if (length == 0) {
                observableInt3.f(8);
            } else {
                uVar.Y.f(spannableStringY);
                observableInt3.f(0);
            }
            TimelineState timelineState6 = uVar.x;
            AdditionalDetail additionalDetails = (timelineState6 == null || (meta6 = timelineState6.getMeta()) == null) ? null : meta6.getAdditionalDetails();
            TimelineState timelineState7 = uVar.x;
            ObservableField observableField2 = uVar.c1;
            ObservableField observableField3 = uVar.C0;
            ObservableField observableField4 = uVar.p0;
            ObservableInt observableInt4 = uVar.A0;
            if (additionalDetails != null) {
                AdditionalDetail additionalDetails2 = (timelineState7 == null || (meta5 = timelineState7.getMeta()) == null) ? null : meta5.getAdditionalDetails();
                String packageValue = additionalDetails2 != null ? additionalDetails2.getPackageValue() : null;
                String packageDetails = additionalDetails2 != null ? additionalDetails2.getPackageDetails() : null;
                String id = (!com.facebook.appevents.j.C((additionalDetails2 == null || (images4 = additionalDetails2.getImages()) == null) ? null : Boolean.valueOf(images4.isEmpty())) || additionalDetails2 == null || (images3 = additionalDetails2.getImages()) == null || (image = (Image) CollectionsKt.U(images3)) == null) ? null : image.getId();
                if ((packageValue != null && packageValue.length() != 0) || ((packageDetails != null && packageDetails.length() != 0) || (id != null && id.length() != 0))) {
                    observableInt4.f(0);
                    observableField4.f(new j0(uVar, packageValue, packageDetails, id, 25));
                    observableField3.f(uVar.c().getString(in.swiggy.android.dash.l.additional_detail_added_text));
                    observableField2.f(uVar.c().getString(in.swiggy.android.dash.l.additional_detail_added_button_text));
                }
            } else if (((timelineState7 == null || (meta4 = timelineState7.getMeta()) == null) ? null : meta4.getCartInfo()) == null) {
                observableInt4.f(8);
            } else {
                TimelineState timelineState8 = uVar.x;
                if (com.facebook.appevents.j.C((timelineState8 == null || (meta3 = timelineState8.getMeta()) == null || (cartInfo2 = meta3.getCartInfo()) == null || (images2 = cartInfo2.getImages()) == null) ? null : Boolean.valueOf(images2.isEmpty()))) {
                    ArrayList arrayList = new ArrayList();
                    TimelineState timelineState9 = uVar.x;
                    if (timelineState9 != null && (meta2 = timelineState9.getMeta()) != null && (cartInfo = meta2.getCartInfo()) != null && (images = cartInfo.getImages()) != null) {
                        for (Image image2 : images) {
                            if (image2 != null) {
                                arrayList.add(image2);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        observableInt4.f(0);
                        observableField4.f(new in.swiggy.android.composer.feature.referral.ui.n(24, uVar, arrayList));
                        observableField3.f(uVar.c().getString(in.swiggy.android.dash.l.partener_uploaded_photos));
                        observableField2.f(uVar.c().getString(in.swiggy.android.dash.l.view_photos));
                    }
                } else {
                    observableInt4.f(8);
                }
            }
            float fC = ((in.swiggy.android.commons.utils.contextservice.b) uVar.a()).b.c() / ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) uVar.a()).u().f12685c).density;
            double d2 = uVar.e1;
            ObservableInt observableInt5 = uVar.c0;
            if (fC <= 700.0f) {
                observableInt5.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) uVar.a()).b.c()) * d2));
            } else if (fC <= 700.0f || fC > 780.0f) {
                observableInt5.f((int) ((d2 + 0.12d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) uVar.a()).b.c())));
            } else {
                observableInt5.f((int) ((d2 + 0.05d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) uVar.a()).b.c())));
            }
            uVar.j();
        }
    }

    public final in.swiggy.android.dash.tracking.map.a g() {
        in.swiggy.android.dash.tracking.map.a aVar = this.G;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mapService");
        throw null;
    }

    public final int i(String str, String str2) {
        if (!str.equalsIgnoreCase(Destination.TYPE_CUSTOMER)) {
            return str.equalsIgnoreCase(Destination.TYPE_STORE) ? in.swiggy.android.commonsui.ui.h.store_pin : in.swiggy.android.commonsui.ui.h.tag_pin;
        }
        if (kotlin.text.x.q(str2, "home", true)) {
            return in.swiggy.android.commonsui.ui.h.home_pin;
        }
        return kotlin.text.x.q(str2, Destination.CUSTOMER_WORK, true) ? in.swiggy.android.commonsui.ui.h.work_pin : in.swiggy.android.commonsui.ui.h.tag_pin;
    }

    public final void j() {
        Object failure;
        com.google.android.gms.maps.g gVar = this.g1;
        if (gVar != null) {
            gVar.f();
            gVar.h().G(false);
            FragmentActivity activity = g().f41308a.getActivity();
            gVar.j(activity != null ? MapStyleOptions.a(activity, in.swiggy.android.commonsui.ui.m.google_maps_style) : null);
            ArrayList arrayList = new ArrayList();
            ArrayList<MarkerOptions> arrayList2 = this.J;
            for (MarkerOptions markerOptions : arrayList2) {
                if (markerOptions.f21238d != null) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = gVar.b(markerOptions);
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Throwable thA = Result.a(failure);
                    if (thA != null) {
                        in.swiggy.android.commons.utils.w.l("MapTimelineStateViewModel", thA);
                    }
                }
                arrayList.add(markerOptions.f21236a);
            }
            if (arrayList2.size() > 1) {
                LatLng[] latLngArr = (LatLng[]) arrayList.toArray(new LatLng[0]);
                gVar.i(in.swiggy.android.utils.toolargetool.d.w(b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length)), 0));
                gVar.i(in.swiggy.android.utils.toolargetool.d.X());
            } else if (arrayList2.size() == 1) {
                gVar.i(in.swiggy.android.utils.toolargetool.d.y(((MarkerOptions) arrayList2.get(0)).f21236a, 16.0f));
            }
            ArrayList arrayList3 = this.O;
            if (arrayList3.size() > 0) {
                com.google.android.gms.maps.model.g gVarD = gVar.d(this.K);
                com.google.android.gms.maps.model.g gVarD2 = gVar.d(this.L);
                gVarD.c(this.M);
                gVarD2.c(this.N);
                gVarD.d(arrayList3);
                gVarD2.d(this.P);
            }
            gVar.o(new com.squareup.wire.a(this, 12));
        }
    }
}
