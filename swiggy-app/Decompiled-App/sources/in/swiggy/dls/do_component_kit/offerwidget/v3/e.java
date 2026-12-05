package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import android.text.SpannableStringBuilder;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    public static in.swiggy.android.dls.span.e a(in.swiggy.android.dls.span.e eVar, List list, TextColor textColor, String str) {
        Iterator it = list.iterator();
        while (true) {
            in.swiggy.android.dls.span.e eVarA = eVar;
            while (it.hasNext()) {
                in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) it.next();
                if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a) {
                    in.swiggy.dls.common_component_kit.util.htmlparser.a aVar = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar;
                    eVarA = a(eVar, aVar.b, textColor, aVar.f79773a);
                } else if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                    if (Intrinsics.e(str, "del")) {
                        eVar.i(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a);
                        eVar.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
                        eVar.f();
                    } else {
                        eVar.i(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a);
                        eVar.b(textColor);
                    }
                }
            }
            return eVarA;
        }
    }

    public static SpannableStringBuilder b(Context context, DoTextInfoV2 doTextInfoV2, TextColor textColor) {
        context.getClass();
        String str = doTextInfoV2.f79601a;
        if (textColor == null) {
            textColor = doTextInfoV2.b;
        }
        str.getClass();
        textColor.getClass();
        return a(new in.swiggy.android.dls.span.e(), new androidx.compose.foundation.lazy.staggeredgrid.j(str, 14).B(), textColor, null).a(context);
    }
}
