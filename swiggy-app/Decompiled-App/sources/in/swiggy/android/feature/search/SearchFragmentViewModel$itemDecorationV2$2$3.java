package in.swiggy.android.feature.search;

import androidx.databinding.ObservableArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchFragmentViewModel$itemDecorationV2$2$3 extends PropertyReference0Impl {
    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.h
    public final Object get() {
        return Integer.valueOf(((ObservableArrayList) this.receiver).size());
    }
}
