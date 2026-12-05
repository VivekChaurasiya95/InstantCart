package in.swiggy.android.commonsui.utils.dls;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.widget.ImageView;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.load.model.m;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements in.swiggy.android.dls.imageloading.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32586a = 1;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f32588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BucketKey$BucketKeyValue f32589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f32590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f32591g;

    public g(i iVar, boolean z, int i2, Map map, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z2) {
        this.b = iVar;
        this.f32588d = z;
        this.f32587c = i2;
        this.f32591g = map;
        this.f32589e = bucketKey$BucketKeyValue;
        this.f32590f = z2;
    }

    @Override // in.swiggy.android.dls.imageloading.g
    public final void a(String str, ImageView imageView, in.swiggy.android.dls.imageloading.f fVar) {
        int i2 = this.f32586a;
        boolean z = this.f32590f;
        Object obj = this.f32591g;
        int i3 = this.f32587c;
        i iVar = this.b;
        int i4 = 0;
        switch (i2) {
            case 0:
                Map map = (Map) obj;
                str.getClass();
                imageView.getClass();
                fVar.getClass();
                Context context = imageView.getContext();
                SharedPreferences sharedPreferences = iVar.f32596a;
                sharedPreferences.getClass();
                boolean z2 = !com.facebook.appevents.j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true) || this.f32588d;
                if (i3 == -1) {
                    TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
                    typedArrayObtainStyledAttributes.getClass();
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    i3 = resourceId;
                }
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                b bVar = new b(applicationContext, str, fVar);
                in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context.getApplicationContext());
                eVar.getClass();
                m mVar = (map.isEmpty() || str.length() <= 0) ? null : new m(str, new f(map, i4));
                androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(r.ERROR_CODE_BAD_REQUEST, true);
                l lVarL = ((l) ((l) eVar.l().v(i3)).W(mVar == null ? str : mVar).C(new com.bumptech.glide.load.engine.d(this.f32589e))).K(bVar).a(new in.swiggy.android.commonsui.glide.g(context, z2));
                l lVarD0 = lVarL;
                if (z) {
                    lVarD0 = lVarL;
                    if (!in.swiggy.android.commons.liteListing.g.b()) {
                        com.bumptech.glide.load.resource.drawable.d dVar = new com.bumptech.glide.load.resource.drawable.d();
                        dVar.f15532a = aVar;
                        lVarD0 = lVarL.d0(dVar);
                    }
                }
                lVarD0.Q(new e(imageView, fVar, 2), null, lVarD0, com.bumptech.glide.util.f.f15609a);
                break;
            default:
                str.getClass();
                imageView.getClass();
                fVar.getClass();
                Context context2 = imageView.getContext();
                SharedPreferences sharedPreferences2 = iVar.f32596a;
                sharedPreferences2.getClass();
                boolean z3 = !com.facebook.appevents.j.O(sharedPreferences2.getString("image_decoding_rgb_565_enabled", "true"), true);
                if (i3 == -1) {
                    TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
                    typedArrayObtainStyledAttributes2.getClass();
                    typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes2.recycle();
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = iVar.f32597c;
                String strSubstring = "";
                try {
                    int iR = StringsKt.R(str, "upload/", 0, false, 6);
                    if (iR != -1) {
                        int i5 = iR + 7;
                        int iR2 = StringsKt.R(str, RemoteSettings.FORWARD_SLASH_STRING, i5, false, 4);
                        strSubstring = (iR2 != -1 && StringsKt.K(str.substring(i5, iR2), ",", false)) ? str.substring(iR2 + 1) : str.substring(i5);
                    }
                } catch (Exception e2) {
                    FirebaseCrashlytics.getInstance().recordException(e2);
                }
                BusinessLine businessLine = (BusinessLine) obj;
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).getClass();
                businessLine.getClass();
                String strF = in.swiggy.android.commons.utils.imageutil.g.f(strSubstring, false, businessLine, 48);
                Context applicationContext2 = context2.getApplicationContext();
                applicationContext2.getClass();
                in.swiggy.android.utils.toolargetool.d.u(imageView, str, strF, this.f32588d, null, new b(applicationContext2, str, fVar), new in.swiggy.android.commonsui.glide.g(context2, z3), this.f32589e, z && !in.swiggy.android.commons.liteListing.g.b());
                break;
        }
    }

    public g(i iVar, int i2, BusinessLine businessLine, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z2) {
        this.b = iVar;
        this.f32587c = i2;
        this.f32591g = businessLine;
        this.f32588d = z;
        this.f32589e = bucketKey$BucketKeyValue;
        this.f32590f = z2;
    }
}
