package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.popupWidget;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.json.d;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/popupWidget/PopupWidgetDataResponsePayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PopupWidgetDataResponsePayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f65804a;
    public final l b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/popupWidget/PopupWidgetDataResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/popupWidget/PopupWidgetDataResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return PopupWidgetDataResponsePayload$$serializer.INSTANCE;
        }
    }

    public PopupWidgetDataResponsePayload(int i2, l lVar, l lVar2) {
        this.f65804a = (i2 & 1) == 0 ? null : lVar;
        if ((i2 & 2) == 0) {
            this.b = new d(EmptyList.f87280a);
        } else {
            this.b = lVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupWidgetDataResponsePayload)) {
            return false;
        }
        PopupWidgetDataResponsePayload popupWidgetDataResponsePayload = (PopupWidgetDataResponsePayload) obj;
        return Intrinsics.e(this.f65804a, popupWidgetDataResponsePayload.f65804a) && Intrinsics.e(this.b, popupWidgetDataResponsePayload.b);
    }

    public final int hashCode() {
        l lVar = this.f65804a;
        return this.b.hashCode() + ((lVar == null ? 0 : lVar.hashCode()) * 31);
    }

    public final String toString() {
        return "PopupWidgetDataResponsePayload(cta=" + this.f65804a + ", dynamicInfo=" + this.b + ")";
    }

    public PopupWidgetDataResponsePayload(l lVar, l lVar2) {
        this.f65804a = lVar;
        this.b = lVar2;
    }
}
