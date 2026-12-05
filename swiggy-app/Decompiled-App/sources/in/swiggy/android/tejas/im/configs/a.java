package in.swiggy.android.tejas.im.configs;

import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.swiggy.im.v1.CustomizeGiftCardItemWidget;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final dagger.a wireGsonProvider;

    public a(dagger.a aVar) {
        aVar.getClass();
        this.wireGsonProvider = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object failure;
        CustomizeGiftCardItemWidget customizeGiftCardItemWidget = (CustomizeGiftCardItemWidget) obj;
        customizeGiftCardItemWidget.getClass();
        if (customizeGiftCardItemWidget.equals(new CustomizeGiftCardItemWidget(null, null, null, null, 15, null))) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            String json = GsonInstrumentation.toJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.wireGsonProvider.get())).a(), customizeGiftCardItemWidget);
            json.getClass();
            failure = new CustomizeItemCardEntity(json);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (CustomizeItemCardEntity) (failure instanceof Result.Failure ? null : failure);
    }
}
