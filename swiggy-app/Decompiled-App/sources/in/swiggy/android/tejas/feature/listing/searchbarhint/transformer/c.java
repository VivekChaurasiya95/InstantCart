package in.swiggy.android.tejas.feature.listing.searchbarhint.transformer;

import com.swiggy.gandalf.widgets.v2.Suggestion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Suggestion suggestion = (Suggestion) obj;
        suggestion.getClass();
        if (Intrinsics.e(suggestion, new Suggestion(null, null, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.searchbarhint.model.a(suggestion.getText());
    }
}
