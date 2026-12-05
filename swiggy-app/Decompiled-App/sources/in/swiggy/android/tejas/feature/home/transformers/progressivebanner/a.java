package in.swiggy.android.tejas.feature.home.transformers.progressivebanner;

import com.swiggy.gandalf.widgets.v2.TextMessage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextMessage textMessage = (TextMessage) obj;
        textMessage.getClass();
        if (Intrinsics.e(textMessage, new TextMessage(null, null, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage(textMessage.getText(), textMessage.getText_colour());
    }
}
