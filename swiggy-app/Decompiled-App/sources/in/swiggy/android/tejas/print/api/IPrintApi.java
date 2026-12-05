package in.swiggy.android.tejas.print.api;

import in.swiggy.android.tejas.print.data.e;
import in.swiggy.android.tejas.print.data.g0;
import in.swiggy.android.tejas.print.data.j;
import in.swiggy.android.tejas.print.data.m;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010J/\u0010\b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004j\b\u0012\u0004\u0012\u00020\f`\u00072\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/print/api/IPrintApi;", "", "Lin/swiggy/android/tejas/print/data/j;", "name", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/print/data/m;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "generatePreSignedURL", "(Lin/swiggy/android/tejas/print/data/j;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/android/tejas/print/data/g0;", "docId", "Lin/swiggy/android/tejas/print/data/e;", "validateDocument", "(Lin/swiggy/android/tejas/print/data/g0;)Lkotlinx/coroutines/flow/g;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPrintApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.print.api.IPrintApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String GENERATE_PRE_SIGNED_URL_API = "/api/v1/instaprint/batch-generate-pre-signed-upload-url";

        @NotNull
        private static final String VALIDATE_DOCUMENT_API = "/api/v1/instaprint/batch-validate-document";

        private Companion() {
        }
    }

    @POST("/api/v1/instaprint/batch-generate-pre-signed-upload-url")
    @NotNull
    g<Response<m>> generatePreSignedURL(@Body @NotNull j name);

    @POST("/api/v1/instaprint/batch-validate-document")
    @NotNull
    g<Response<e>> validateDocument(@Body @NotNull g0 docId);
}
