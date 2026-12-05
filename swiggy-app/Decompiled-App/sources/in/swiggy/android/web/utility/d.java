package in.swiggy.android.web.utility;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.web.tejas.resources.l;
import in.swiggy.android.web.tejas.resources.p;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.m;
import kotlin.text.Charsets;
import okio.g;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68655a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f68656c;

    public d(Context context, f fVar, SharedPreferences sharedPreferences) {
        context.getClass();
        fVar.getClass();
        sharedPreferences.getClass();
        this.f68655a = context;
        this.b = fVar;
        this.f68656c = sharedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    public final void a(int i2, int i3) throws Exception {
        p pVarL;
        String str;
        int i4;
        Object next;
        int i5;
        AssetManager assetManager;
        String[] strArr;
        f fVar;
        String str2;
        InputStream inputStreamOpen;
        Context context = this.f68655a;
        if (context.getFilesDir() != null) {
            f fVar2 = this.b;
            String strE = fVar2.e();
            SharedPreferences sharedPreferences = this.f68656c;
            if (sharedPreferences.getBoolean("cleanup_old_resources", true)) {
                File file = new File(strE);
                if (file.exists()) {
                    file.delete();
                }
                com.facebook.appevents.internal.e.P(sharedPreferences, "cleanup_old_resources", Boolean.FALSE);
            }
            int i6 = 0;
            if (i2 > sharedPreferences.getInt("version_assets_backup", 0)) {
                try {
                    InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i3);
                    inputStreamOpenRawResource.getClass();
                    pVarL = in.swiggy.android.mxn_common.helpers.b.L(Response.success(m.t().a(new String(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.I(inputStreamOpenRawResource), Charsets.UTF_8), in.swiggy.android.web.tejas.resources.m.class)));
                } catch (IOException e2) {
                    w.l("WebAssetsBackupUtility", e2);
                    pVarL = null;
                }
                if (pVarL != null) {
                    String str3 = pVarL.f68641a;
                    String str4 = "web_assets_version";
                    String string = sharedPreferences.getString("web_assets_version", null);
                    if (string == null || !string.equals(str3)) {
                        if (strE != null) {
                            File file2 = new File(strE);
                            if (!file2.exists()) {
                                file2.mkdir();
                            }
                        }
                        AssetManager assets = context.getAssets();
                        String[] list = assets.list("web_resources");
                        if (list != null) {
                            int length = list.length;
                            int i7 = 0;
                            while (i6 < length) {
                                String str5 = list[i6];
                                Iterator it = pVarL.b.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        i4 = i6;
                                        next = null;
                                        break;
                                    } else {
                                        next = it.next();
                                        i4 = i6;
                                        if (Intrinsics.e(((l) next).getContentLink(), URLDecoder.decode(str5, "UTF-8"))) {
                                            break;
                                        } else {
                                            i6 = i4;
                                        }
                                    }
                                }
                                l lVar = (l) next;
                                if (lVar == null || (fVar2.c(str5) && (!fVar2.c(str5) || fVar2.j(str5, lVar.getSha256Hash())))) {
                                    i5 = i4;
                                    assetManager = assets;
                                    strArr = list;
                                    fVar = fVar2;
                                    str2 = str4;
                                } else {
                                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                    try {
                                        inputStreamOpen = assets.open("web_resources/" + str5);
                                        AssetManager assetManager2 = assets;
                                        try {
                                            strArr = list;
                                            i5 = i4;
                                            fVar = fVar2;
                                            str2 = str4;
                                            assetManager = assetManager2;
                                            try {
                                                androidx.compose.foundation.text.contextmenu.provider.d dVar = new androidx.compose.foundation.text.contextmenu.provider.d(str5, ref$ObjectRef, this, lVar, 24);
                                                if (inputStreamOpen != null && strE != null) {
                                                    dVar.invoke(inputStreamOpen, strE);
                                                }
                                                if (inputStreamOpen != null) {
                                                    inputStreamOpen.close();
                                                }
                                                g gVar = (g) ref$ObjectRef.f87429a;
                                                if (gVar != null) {
                                                    gVar.close();
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    w.l("WebAssetsBackupUtility", th);
                                                    if (inputStreamOpen != null) {
                                                        inputStreamOpen.close();
                                                    }
                                                    g gVar2 = (g) ref$ObjectRef.f87429a;
                                                    if (gVar2 != null) {
                                                        gVar2.close();
                                                    }
                                                    i7 = 1;
                                                } catch (Throwable th2) {
                                                    if (inputStreamOpen != null) {
                                                        inputStreamOpen.close();
                                                    }
                                                    g gVar3 = (g) ref$ObjectRef.f87429a;
                                                    if (gVar3 != null) {
                                                        gVar3.close();
                                                    }
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            i5 = i4;
                                            assetManager = assetManager2;
                                            strArr = list;
                                            fVar = fVar2;
                                            str2 = str4;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        i5 = i4;
                                        assetManager = assets;
                                        strArr = list;
                                        fVar = fVar2;
                                        str2 = str4;
                                        inputStreamOpen = null;
                                    }
                                }
                                i6 = i5 + 1;
                                str4 = str2;
                                assets = assetManager;
                                list = strArr;
                                fVar2 = fVar;
                            }
                            str = str4;
                            i6 = i7;
                        } else {
                            str = "web_assets_version";
                        }
                    } else {
                        str = "web_assets_version";
                    }
                    if (i6 == 0) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(str, str3);
                        editorEdit.putInt("version_assets_backup", i2);
                        editorEdit.apply();
                    }
                }
            }
        }
    }
}
