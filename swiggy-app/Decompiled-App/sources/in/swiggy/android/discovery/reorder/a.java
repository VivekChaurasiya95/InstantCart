package in.swiggy.android.discovery.reorder;

import android.content.Context;
import in.swiggy.android.commons.utils.w;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.searchkit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f42326a;

    public a(Context context) {
        context.getClass();
        this.f42326a = context;
    }

    @Override // in.swiggy.android.searchkit.f
    public final List d() {
        String name;
        Object objB;
        try {
            InputStream inputStreamOpen = this.f42326a.getResources().getAssets().open("emoji_db.json");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                bufferedReader.close();
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                if (StringsKt.T(strS)) {
                    objB = null;
                } else {
                    try {
                        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(strS, new kotlinx.serialization.internal.e(in.swiggy.android.searchkit.exploretab.c.Companion.serializer(), 0));
                    } catch (Throwable th) {
                        w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception("Something wrong while decoding : " + th.getMessage()));
                        objB = null;
                    }
                }
                return (List) objB;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    com.facebook.appevents.c.j(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return null;
        }
    }
}
