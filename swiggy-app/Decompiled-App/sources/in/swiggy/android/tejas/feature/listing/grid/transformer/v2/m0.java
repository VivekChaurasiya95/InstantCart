package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.presentation.food.v2.Token;
import com.swiggy.presentation.food.v2.TokenText;
import com.swiggy.presentation.food.v2.TokenType;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textStyleTransformer;

    public m0(k0 k0Var) {
        this.textStyleTransformer = k0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TokenText tokenText = (TokenText) obj;
        tokenText.getClass();
        ArrayList arrayList = new ArrayList();
        for (Token token : tokenText.getToken()) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.textStyleTransformer;
            ImageInfoLayoutCard.TextStyle text_style = token.getText_style();
            if (text_style == null) {
                text_style = new ImageInfoLayoutCard.TextStyle(null, null, null, null, null, 31, null);
            }
            TextStyle textStyle = (TextStyle) cVar.transform(text_style);
            String value_ = token.getValue_();
            TokenType type = token.getType();
            arrayList.add(new in.swiggy.android.tejas.feature.menu.header.model.g(value_, textStyle, Intrinsics.e(type, TokenType.TOKEN_TYPE_TEXT.INSTANCE) ? in.swiggy.android.tejas.feature.menu.header.model.TokenType.TEXT : Intrinsics.e(type, TokenType.TOKEN_TYPE_IMAGE.INSTANCE) ? in.swiggy.android.tejas.feature.menu.header.model.TokenType.IMAGE : in.swiggy.android.tejas.feature.menu.header.model.TokenType.INVALID));
        }
        return new in.swiggy.android.tejas.feature.menu.header.model.h(arrayList);
    }
}
