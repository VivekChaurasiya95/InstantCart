package in.swiggy.android.commonsFeature.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.camera.camera2.internal.l;
import com.bumptech.glide.manager.q;
import com.facebook.appevents.j;
import com.facebook.network.connectionclass.ConnectionQuality;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f32079a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f32080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f32083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f32084g;

    public a(SharedPreferences sharedPreferences, c cVar, k kVar) {
        sharedPreferences.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f32079a = sharedPreferences;
        this.b = cVar;
        this.f32080c = kVar;
        this.f32081d = "https://de-docs.s3.amazonaws.com/photographs/";
        this.f32082e = "https://de-docs.s3.amazonaws.com/de-images/";
        this.f32083f = "delivery_media/";
        this.f32084g = "de-images/";
        String string = sharedPreferences.getString("de_image_prefix", "https://de-docs.s3.amazonaws.com/photographs/");
        this.f32081d = string == null ? "" : string;
        String string2 = sharedPreferences.getString("de_image_prefix_v2", "https://de-docs.s3.amazonaws.com/de-images/");
        this.f32082e = string2 == null ? "" : string2;
        String string3 = sharedPreferences.getString("de_cloudinary_folder", "delivery_media/");
        this.f32083f = string3 == null ? "" : string3;
        String string4 = sharedPreferences.getString("de_cloudinary_folder_v2", "de-images/");
        this.f32084g = string4 != null ? string4 : "";
    }

    public final String a(String str) {
        String strT;
        String str2;
        String str3 = this.f32081d;
        boolean zX = x.x(str, str3, false);
        String str4 = this.f32082e;
        if (!zX && !x.x(str, str4, false)) {
            return str;
        }
        if (x.x(str, str3, false)) {
            strT = x.t(str, str3, "", false);
        } else {
            strT = x.x(str, str4, false) ? x.t(str, str4, "", false) : "";
        }
        if (x.x(str, str3, false)) {
            str2 = this.f32083f;
        } else {
            str2 = x.x(str, str4, false) ? this.f32084g : "";
        }
        String strO = l.o(str2, strT);
        String string = this.f32079a.getString("android_de_image_face_crop", "true");
        if (string == null) {
            string = "";
        }
        boolean zO = j.O(string, false);
        k kVar = this.f32080c;
        c cVar = this.b;
        if (!zO) {
            return c.l(cVar, kVar.n(g.dimen_46dp), kVar.n(g.dimen_46dp), strO, null, 56);
        }
        int iN = kVar.n(g.dimen_46dp);
        int iN2 = kVar.n(g.dimen_46dp);
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
        context.getClass();
        ConnectionQuality connectionQualityC = q.d().c(context);
        in.swiggy.android.commons.utils.imageutil.g gVar2 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
        in.swiggy.android.commons.utils.imageutil.g.x(context);
        if (((Boolean) in.swiggy.android.commons.utils.imageutil.g.f31999k.getF87262a()).booleanValue() && connectionQualityC != ConnectionQuality.EXCELLENT && connectionQualityC != ConnectionQuality.GOOD) {
        }
        if (!com.google.android.play.core.appupdate.b.v0(strO)) {
            return "";
        }
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(in.swiggy.android.commons.utils.imageutil.g.f31997i).appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE).appendPath("upload");
        connectionQualityC.getClass();
        boolean zO2 = in.swiggy.android.commons.utils.imageutil.g.o();
        ArrayList arrayList = new ArrayList();
        arrayList.add("c_crop");
        arrayList.add("g_face");
        arrayList.add("c_thumb");
        arrayList.add("fl_lossy");
        arrayList.add(in.swiggy.android.commons.utils.imageutil.g.f31991c);
        if (iN > 0) {
            com.appsflyer.internal.k.q(in.swiggy.android.commons.utils.imageutil.g.g(iN, connectionQualityC, context), "h_", arrayList);
            com.appsflyer.internal.k.q(in.swiggy.android.commons.utils.imageutil.g.g(iN2, connectionQualityC, context), "w_", arrayList);
        }
        arrayList.add(in.swiggy.android.commons.utils.imageutil.g.n(connectionQualityC, zO2, context));
        String string2 = builderAppendPath.appendEncodedPath(CollectionsKt.b0(arrayList, ",", null, null, null, 62)).appendEncodedPath(strO).build().toString();
        string2.getClass();
        return string2;
    }
}
