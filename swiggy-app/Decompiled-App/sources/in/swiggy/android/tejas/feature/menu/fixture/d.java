package in.swiggy.android.tejas.feature.menu.fixture;

import android.content.Context;
import com.swiggy.gandalf.widgets.v2.Response;
import defpackage.w;
import j$.time.Instant;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private static final String DUMMY_CONVERTER_BASE_URL = "https://menu-comparison-fixture.invalid/";

    @NotNull
    private final Context context;

    @NotNull
    private final Lazy converter$delegate;

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    private static final MediaType JSON_MEDIA_TYPE = MediaType.INSTANCE.get("application/json");

    public d(Context context) {
        context.getClass();
        this.context = context;
        this.converter$delegate = LazyKt.lazy(new in.swiggy.android.systemcheck.tools.c(19));
    }

    public final Response a(b bVar) throws IOException {
        bVar.getClass();
        InputStream inputStreamOpen = this.context.getAssets().open(bVar.a());
        inputStreamOpen.getClass();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
        try {
            String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
            bufferedReader.close();
            Instant instantNow = Instant.now();
            instantNow.getClass();
            Object objConvert = ((Converter) this.converter$delegate.getF87262a()).convert(ResponseBody.INSTANCE.create(e.a(strS, instantNow), JSON_MEDIA_TYPE));
            if (objConvert != null) {
                return (Response) objConvert;
            }
            kotlinx.io.a.q(w.k("Unable to parse menu comparison fixture: ", bVar.a()));
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(bufferedReader, th);
                throw th2;
            }
        }
    }
}
