package in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert;

import android.graphics.Color;
import com.swiggy.gandalf.widgets.v2.PostOrderReminderWidget;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.validator.a {
    @Override // in.swiggy.android.tejas.validator.a
    public final boolean a(Object obj) {
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        postOrderReminderWidget.getClass();
        RichText text_info = postOrderReminderWidget.getText_info();
        String title_color = text_info != null ? text_info.getTitle_color() : null;
        if (title_color == null) {
            title_color = "";
        }
        try {
            Color.parseColor(title_color);
            RichText text_info2 = postOrderReminderWidget.getText_info();
            String subtitle_color = text_info2 != null ? text_info2.getSubtitle_color() : null;
            try {
                Color.parseColor(subtitle_color != null ? subtitle_color : "");
                try {
                    Color.parseColor(postOrderReminderWidget.getTimer_text_color());
                    return true;
                } catch (Exception e2) {
                    w.l("ColorUtils", e2);
                    return false;
                }
            } catch (Exception e3) {
                w.l("ColorUtils", e3);
                return false;
            }
        } catch (Exception e4) {
            w.l("ColorUtils", e4);
            return false;
        }
    }
}
