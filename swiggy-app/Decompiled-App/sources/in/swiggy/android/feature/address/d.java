package in.swiggy.android.feature.address;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.exoplayer2.text.cea.i;
import com.google.android.gms.maps.g;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.maps.android.ui.RotationLayout;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import in.swiggy.android.tejas.feature.recommends.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.internal.r;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.t;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47628a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f47629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f47630d;

    public d(k kVar) {
        kVar.getClass();
        this.f47628a = kVar;
        this.b = new ArrayList();
        this.f47629c = new ArrayList();
    }

    public static LatLng a(List list) {
        com.google.android.gms.maps.model.d dVar = new com.google.android.gms.maps.model.d();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            dVar.b(new LatLng(((e) list.get(i2)).getLat(), ((e) list.get(i2)).getLng()));
        }
        return dVar.a().a();
    }

    public static double b(double d2, double d3) {
        double radians = Math.toRadians(d2);
        double radians2 = Math.toRadians(d3);
        return (Math.cos(radians2) * Math.cos(radians)) / Math.sqrt((Math.sin(radians) * (Math.sin(radians) * 4.0680631590769E13d)) + (Math.cos(radians) * (Math.cos(radians) * 4.040829980355529E13d)));
    }

    public Object c(LocationGps locationGps, kotlin.coroutines.d dVar) throws Throwable {
        this.f47629c = null;
        this.f47630d = null;
        Object objCollect = new n(((in.swiggy.android.swiggylocation.location.b) this.f47628a).a((LocationManager) this.b, locationGps), new MapGpsLocationHandler$pickCurrentLocation$2(this, null), 1).collect(new t(r.f88037a, new MapGpsLocationHandler$pickCurrentLocation$3(this, null)), dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objCollect != coroutineSingletons) {
            objCollect = Unit.f87273a;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = Unit.f87273a;
        }
        return objCollect == coroutineSingletons ? objCollect : Unit.f87273a;
    }

    public void d(Context context, LatLng latLng, String str, LatLng latLng2) {
        float f2;
        k kVar = (k) this.f47628a;
        g gVar = (g) this.f47630d;
        if (gVar != null) {
            i iVar = new i(13);
            com.google.maps.android.ui.a aVar = new com.google.maps.android.ui.a(context.getResources());
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(com.google.maps.android.c.amu_text_bubble, (ViewGroup) null);
            iVar.b = viewGroup;
            TextView textView = (TextView) ((RotationLayout) viewGroup.getChildAt(0)).findViewById(com.google.maps.android.b.amu_text);
            aVar.f23453c = -1;
            iVar.y(aVar);
            int i2 = com.google.maps.android.d.amu_Bubble_TextAppearance_Dark;
            if (textView != null) {
                textView.setTextAppearance(context, i2);
            }
            aVar.f23453c = kVar.a(f.blackGrape90);
            iVar.y(aVar);
            boolean z = b(latLng2.f21233a, latLng2.b) < b(latLng.f21233a, latLng.b);
            Drawable drawableF = kVar.f(in.swiggy.android.commonapp.g.right_side_bubble);
            if (z) {
                drawableF = kVar.f(in.swiggy.android.commonapp.g.left_side_bubble);
                f2 = 1.0f;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float f3 = f2;
            iVar.y(drawableF);
            int i3 = o.TextBold11spBlackGrape100;
            if (textView != null) {
                textView.setTextAppearance(context, i3);
            }
            if (textView != null) {
                textView.setText(str);
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            viewGroup.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            int measuredWidth = viewGroup.getMeasuredWidth();
            int measuredHeight = viewGroup.getMeasuredHeight();
            viewGroup.layout(0, 0, measuredWidth, measuredHeight);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(0);
            viewGroup.draw(new Canvas(bitmapCreateBitmap));
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.f21236a = latLng;
            markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmapCreateBitmap);
            markerOptions.f21239e = f2;
            markerOptions.f21240f = f3;
            markerOptions.f21247m = 0.9f;
            com.google.android.gms.maps.model.e eVarB = gVar.b(markerOptions);
            if (eVarB != null) {
                ((ArrayList) this.b).add(eVarB);
            }
        }
    }

    public void e(float f2, int i2, int i3, List list) {
        PolygonOptions polygonOptions = new PolygonOptions();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            polygonOptions.f21256a.add(new LatLng(eVar.getLat(), eVar.getLng()));
        }
        polygonOptions.f21258d = i2;
        polygonOptions.f21257c = f2;
        polygonOptions.f21259e = i3;
        g gVar = (g) this.f47630d;
        com.google.android.gms.maps.model.f fVarC = gVar != null ? gVar.c(polygonOptions) : null;
        if (fVarC != null) {
            ((ArrayList) this.f47629c).add(fVarC);
        }
    }

    public d(in.swiggy.android.swiggylocation.location.b bVar, LocationManager locationManager) {
        bVar.getClass();
        locationManager.getClass();
        this.f47628a = bVar;
        this.b = locationManager;
    }

    public d(in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        this.f47628a = gVar;
        this.b = aVar;
        this.f47629c = bVar;
        this.f47630d = aVar2;
    }
}
