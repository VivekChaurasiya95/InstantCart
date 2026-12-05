package in.swiggy.android.tejas.feature.bot.transformers;

import com.swiggy.gandalf.widgets.v2.Nudge;
import in.swiggy.android.tejas.feature.bot.f;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Nudge nudge = (Nudge) obj;
        nudge.getClass();
        return new f(nudge.getPrompt(), nudge.getText());
    }
}
