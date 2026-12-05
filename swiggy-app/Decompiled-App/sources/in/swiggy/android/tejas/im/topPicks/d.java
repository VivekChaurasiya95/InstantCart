package in.swiggy.android.tejas.im.topPicks;

import com.swiggy.im.v1.TopPicksCard;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TopPicksCard.Tag tag = (TopPicksCard.Tag) obj;
        tag.getClass();
        return new in.swiggy.android.tejas.im.topPicks.data.b(tag.getText(), tag.getText_color(), tag.getText_style(), tag.getBackground_color(), tag.getBorder_color());
    }
}
