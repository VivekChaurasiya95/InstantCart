package in.swiggy.android.tejas.commons.feature.listing.cta.transformer;

import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
import in.swiggy.android.tejas.commons.extensions.a;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/cta/transformer/ToolTipInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/FontTransformer;", "fontTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/FontTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;)Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/FontTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ToolTipInfoTransformer implements c {

    @NotNull
    private final FontTransformer fontTransformer;

    public ToolTipInfoTransformer(@NotNull FontTransformer fontTransformer) {
        fontTransformer.getClass();
        this.fontTransformer = fontTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ToolTipInfoEntity transform(@NotNull TooltipInfo t) {
        Object failure;
        t.getClass();
        if (t.getText().length() == 0) {
            return null;
        }
        try {
            k kVar = Result.b;
            t.getText_font_name();
            ProtoAdapter<FontName> protoAdapter = FontName.ADAPTER;
            failure = a.a(t.getText_font_name());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        FontName fontName = (FontName) failure;
        return new ToolTipInfoEntity(t.getText(), t.getText_colour(), t.getBg_colour(), fontName != null ? this.fontTransformer.transform(fontName) : null, Integer.valueOf(t.getFrequency_capping()), Integer.valueOf(t.getDuration()), t.getIcon());
    }
}
