package in.swiggy.android.tejas.network.kotlinxSerialization;

import java.lang.reflect.Type;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.h;
import kotlinx.serialization.k;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.mobilenativefoundation.store.store5.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public /* synthetic */ e(int i2) {
        this();
    }

    public abstract Object a(kotlinx.serialization.b bVar, ResponseBody responseBody);

    public abstract k b();

    public final KSerializer c(Type type) {
        type.getClass();
        return p.c(((kotlinx.serialization.json.b) b()).b, type);
    }

    public abstract RequestBody d(MediaType mediaType, h hVar, Object obj);

    private e() {
    }
}
