package in.swiggy.android.tejas.feature.dataplatform;

import in.swiggy.android.tejas.feature.dataplatform.api.IMessageApi;
import in.swiggy.android.tejas.r;
import io.reactivex.t;
import java.util.List;
import kotlin.collections.CollectionsKt;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String EMPTY_MESSAGE_LIST_IN_REQUEST = "empty_message_list";

    @NotNull
    private final IMessageApi api;

    public b(IMessageApi iMessageApi) {
        this.api = iMessageApi;
    }

    public final t a(List list) {
        list.getClass();
        if (list.size() == 1) {
            return this.api.sendMessage((in.swiggy.android.tejas.feature.dataplatform.model.a) CollectionsKt.U(list));
        }
        return list.size() > 1 ? this.api.sendBulkMessage(list) : t.b(Response.error(r.ERROR_CODE_BAD_REQUEST, ResponseBody.Companion.create$default(ResponseBody.INSTANCE, EMPTY_MESSAGE_LIST_IN_REQUEST, (MediaType) null, 1, (Object) null)));
    }
}
