package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Icon;
import com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAHeaderData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAHeaderIconData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NBAHeaderDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBAHeaderDataTransformer implements c {

    @NotNull
    private final c textInfoTransformer;

    public NBAHeaderDataTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NBAHeaderData transform(@NotNull TextContentWidget$ContentBlock t) {
        NBAHeaderIconData nBAHeaderIconData;
        t.getClass();
        if (Intrinsics.e(t, new TextContentWidget$ContentBlock(null, null, null, null, 15, null))) {
            return null;
        }
        c cVar = this.textInfoTransformer;
        TextInfo text = t.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(text);
        Icon icon = t.getIcon();
        if (icon != null) {
            String id = icon.getId();
            if (id == null) {
                id = "";
            }
            String color = icon.getColor();
            if (color == null) {
                color = "";
            }
            Container.ContainerSize size = icon.getSize();
            String string = size != null ? size.toString() : null;
            nBAHeaderIconData = new NBAHeaderIconData(id, color, string != null ? string : "");
        } else {
            nBAHeaderIconData = null;
        }
        return new NBAHeaderData(textInfoV2, null, nBAHeaderIconData);
    }
}
