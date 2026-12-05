package in.swiggy.android.commons.utils.gson;

import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {
    public b(int i2) {
        switch (i2) {
            case 1:
                GsonBuilder gsonBuilder = new GsonBuilder();
                in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
                Class cls = Boolean.TYPE;
                gsonBuilder.registerTypeAdapter(cls, aVar);
                gsonBuilder.registerTypeAdapter(cls, aVar);
                gsonBuilder.serializeNulls().setLenient();
                this.f31976a = gsonBuilder.create();
                break;
            default:
                this.f31976a = new GsonBuilder().disableHtmlEscaping().create();
                break;
        }
    }
}
