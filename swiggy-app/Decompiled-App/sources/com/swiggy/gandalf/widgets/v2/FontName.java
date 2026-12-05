package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Æ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\bq\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:n\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrsB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001Î\u0001tuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001Î\u0001Ï\u0001Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001Ù\u0001Ú\u0001Û\u0001Ü\u0001Ý\u0001Þ\u0001ß\u0001à\u0001¨\u0006á\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FONT_NAME_INVALID", "FONT_NAME_BLACK", "FONT_NAME_BOLD", "FONT_NAME_CONDENSED_BOLD", "FONT_NAME_CONDENSED_REGULAR", "FONT_NAME_EXTRA_BOLD", "FONT_NAME_LIGHT", "FONT_NAME_MEDIUM", "FONT_NAME_REGULAR", "FONT_NAME_SEMI_BOLD", "FONT_NAME_HEADER_H1", "FONT_NAME_HEADER_H2", "FONT_NAME_HEADER_H3", "FONT_NAME_HEADER_H4", "FONT_NAME_HEADER_H5", "FONT_NAME_CAPTION_TEXT", "FONT_NAME_BUTTON_BT2", "FONT_NAME_HEADER_H3_REG", "FONT_NAME_HEADER_H3_MED", "FONT_NAME_SUB_HEADER_S1_REG", "FONT_NAME_SUB_HEADER_S1_BOLD", "FONT_NAME_BODY_B1_REG", "FONT_NAME_BODY_B1_MED", "FONT_NAME_BODY_B1_BOLD", "FONT_NAME_BODY_B2_REG", "FONT_NAME_BODY_B2_MED", "FONT_NAME_BODY_B2_BOLD", "FONT_NAME_BODY_B3_REG", "FONT_NAME_BODY_B3_MED", "FONT_NAME_ALL_CAPS_AC1", "FONT_NAME_BUTTON_TEXT_ACB_T1", "FONT_NAME_BUTTON_TEXT_BT3", "FONT_NAME_BUTTON_TEXT_BT4", "FONT_NAME_BUTTON_TEXT_BT5", "FONT_NAME_TAG_TEXT", "FONT_NAME_DISCOUNT_HEADER_H1", "FONT_NAME_DISCOUNT_SUB_HEADER_S1", "FONT_NAME_DISCOUNT_HEADER_H2", "FONT_NAME_DISCOUNT_HEADER_H3", "FONT_NAME_DISCOUNT_HEADER_H4", "FONT_NAME_DISCOUNT_SUB_HEADER_S2", "FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE", "FONT_NAME_DISCOUNT_INACTIVE", "FONT_NAME_DISCOUNT_BODY_B1", "FONT_NAME_DISCOUNT_MAIN", "FONT_NAME_DISCOUNT_SUBTEXT", "FONT_NAME_DISCOUNT_ONE_TITLE_LARGE", "FONT_NAME_DISCOUNT_ONE_TITLE_SMALL", "FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL", "FONT_NAME_V2_HERO_NEUTRAL_BLACK", "FONT_NAME_V2_HERO_NEUTRAL_BOLD", "FONT_NAME_V2_HEADER1_NEUTRAL_BLACK", "FONT_NAME_V2_HEADER1_NEUTRAL_BOLD", "FONT_NAME_V2_HEADER2_NEUTRAL_BLACK", "FONT_NAME_V2_HEADER2_NEUTRAL_BOLD", "FONT_NAME_V2_HEADER2_CONDENSED_BLACK", "FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD", "FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM", "FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK", "FONT_NAME_V2_BODY1_NEUTRAL_BLACK", "FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM", "FONT_NAME_V2_BODY1_NEUTRAL_REGULAR", "FONT_NAME_V2_BODY1_CONDENSED_BLACK", "FONT_NAME_V2_BODY1_CONDENSED_BOLD", "FONT_NAME_V2_BODY1_CONDENSED_MEDIUM", "FONT_NAME_V2_BODY2_NEUTRAL_BOLD", "FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM", "FONT_NAME_V2_BODY2_NEUTRAL_REGULAR", "FONT_NAME_V2_BODY2_CONDENSED_BLACK", "FONT_NAME_V2_BODY2_CONDENSED_BOLD", "FONT_NAME_V2_BODY2_CONDENSED_MEDIUM", "FONT_NAME_V2_BODY3_NEUTRAL_BLACK", "FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM", "FONT_NAME_V2_BODY3_NEUTRAL_REGULAR", "FONT_NAME_V2_BODY3_CONDENSED_BLACK", "FONT_NAME_V2_BODY3_CONDENSED_BOLD", "FONT_NAME_V2_BODY3_CONDENSED_MEDIUM", "FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK", "FONT_NAME_V2_CAPTION_NEUTRAL_BLACK", "FONT_NAME_V2_CAPTION_NEUTRAL_BOLD", "FONT_NAME_V2_CAPTION_CONDENSED_BLACK", "FONT_NAME_V2_CAPTION_CONDENSED_BOLD", "FONT_NAME_V2_BODY3_NEUTRAL_BOLD", "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED", "FONT_NAME_V2_BODY1_NEUTRAL_BOLD", "FONT_NAME_V2_HEADER1_CONDENSED_BLACK", "FONT_NAME_BODY_B3_BOLD", "FONT_NAME_V2_OVERLINE_MEDIUM", "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD", "FONT_NAME_HEADER_H5_BLACK", "FONT_NAME_HEADER_H2_BIGGER", "FONT_NAME_HEADER_H3_BIGGER", "FONT_NAME_HEADER_H4_BIGGER", "FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM", "FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR", "FONT_NAME_SUBHEADING2_NEUTRAL_BLACK", "FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM", "FONT_NAME_SUBHEADING2_NEUTRAL_BOLD", "FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK", "FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM", "FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED", "FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD", "FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR", "FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK", "FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD", "FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM", "FONT_NAME_V2_BODY2_NEUTRAL_BLACK", "FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_ALL_CAPS_AC1;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B1_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B1_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B2_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B2_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B2_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B3_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B3_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B3_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_BT2;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_ACB_T1;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_BT3;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_BT4;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_BT5;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_CAPTION_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_CONDENSED_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_BODY_B1;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_MAIN;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_TITLE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_TITLE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_SUBTEXT;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S1;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S2;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_EXTRA_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H2_BIGGER;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3_BIGGER;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H4_BIGGER;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H5;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H5_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SEMI_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUBHEADING2_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUBHEADING2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUB_HEADER_S1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUB_HEADER_S1_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_TAG_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_CONDENSED_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_CONDENSED_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_CONDENSED_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER1_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER1_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER1_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER2_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER2_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HERO_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HERO_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FontName implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FontName> ADAPTER = new f8(kotlin.jvm.internal.q.a(FontName.class), Syntax.PROTO_3, FONT_NAME_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26731a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static FontName a(int i2) {
            switch (i2) {
                case 0:
                    return FONT_NAME_INVALID.INSTANCE;
                case 1:
                    return FONT_NAME_BLACK.INSTANCE;
                case 2:
                    return FONT_NAME_BOLD.INSTANCE;
                case 3:
                    return FONT_NAME_CONDENSED_BOLD.INSTANCE;
                case 4:
                    return FONT_NAME_CONDENSED_REGULAR.INSTANCE;
                case 5:
                    return FONT_NAME_EXTRA_BOLD.INSTANCE;
                case 6:
                    return FONT_NAME_LIGHT.INSTANCE;
                case 7:
                    return FONT_NAME_MEDIUM.INSTANCE;
                case 8:
                    return FONT_NAME_REGULAR.INSTANCE;
                case 9:
                    return FONT_NAME_SEMI_BOLD.INSTANCE;
                case 10:
                    return FONT_NAME_HEADER_H1.INSTANCE;
                case 11:
                    return FONT_NAME_HEADER_H2.INSTANCE;
                case 12:
                    return FONT_NAME_HEADER_H3.INSTANCE;
                case 13:
                    return FONT_NAME_HEADER_H4.INSTANCE;
                case 14:
                    return FONT_NAME_HEADER_H5.INSTANCE;
                case 15:
                    return FONT_NAME_CAPTION_TEXT.INSTANCE;
                case 16:
                    return FONT_NAME_BUTTON_BT2.INSTANCE;
                case 17:
                    return FONT_NAME_HEADER_H3_REG.INSTANCE;
                case 18:
                    return FONT_NAME_HEADER_H3_MED.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return FONT_NAME_SUB_HEADER_S1_REG.INSTANCE;
                case 20:
                    return FONT_NAME_SUB_HEADER_S1_BOLD.INSTANCE;
                case 21:
                    return FONT_NAME_BODY_B1_REG.INSTANCE;
                case 22:
                    return FONT_NAME_BODY_B1_MED.INSTANCE;
                case 23:
                    return FONT_NAME_BODY_B1_BOLD.INSTANCE;
                case 24:
                    return FONT_NAME_BODY_B2_REG.INSTANCE;
                case 25:
                    return FONT_NAME_BODY_B2_MED.INSTANCE;
                case 26:
                    return FONT_NAME_BODY_B2_BOLD.INSTANCE;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return FONT_NAME_BODY_B3_REG.INSTANCE;
                case 28:
                    return FONT_NAME_BODY_B3_MED.INSTANCE;
                case 29:
                    return FONT_NAME_ALL_CAPS_AC1.INSTANCE;
                case 30:
                    return FONT_NAME_BUTTON_TEXT_ACB_T1.INSTANCE;
                case 31:
                    return FONT_NAME_BUTTON_TEXT_BT3.INSTANCE;
                case 32:
                    return FONT_NAME_BUTTON_TEXT_BT4.INSTANCE;
                case 33:
                    return FONT_NAME_BUTTON_TEXT_BT5.INSTANCE;
                case 34:
                    return FONT_NAME_TAG_TEXT.INSTANCE;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return FONT_NAME_DISCOUNT_HEADER_H1.INSTANCE;
                case 36:
                    return FONT_NAME_DISCOUNT_SUB_HEADER_S1.INSTANCE;
                case 37:
                    return FONT_NAME_DISCOUNT_HEADER_H2.INSTANCE;
                case 38:
                    return FONT_NAME_DISCOUNT_HEADER_H3.INSTANCE;
                case 39:
                    return FONT_NAME_DISCOUNT_HEADER_H4.INSTANCE;
                case 40:
                    return FONT_NAME_DISCOUNT_SUB_HEADER_S2.INSTANCE;
                case RequestError.NO_DEV_KEY /* 41 */:
                    return FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE.INSTANCE;
                case 42:
                    return FONT_NAME_DISCOUNT_INACTIVE.INSTANCE;
                case 43:
                    return FONT_NAME_DISCOUNT_BODY_B1.INSTANCE;
                case 44:
                    return FONT_NAME_DISCOUNT_MAIN.INSTANCE;
                case 45:
                    return FONT_NAME_DISCOUNT_SUBTEXT.INSTANCE;
                case 46:
                    return FONT_NAME_DISCOUNT_ONE_TITLE_LARGE.INSTANCE;
                case 47:
                    return FONT_NAME_DISCOUNT_ONE_TITLE_SMALL.INSTANCE;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    return FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL.INSTANCE;
                case 49:
                    return FONT_NAME_V2_HERO_NEUTRAL_BLACK.INSTANCE;
                case 50:
                    return FONT_NAME_V2_HERO_NEUTRAL_BOLD.INSTANCE;
                case 51:
                    return FONT_NAME_V2_HEADER1_NEUTRAL_BLACK.INSTANCE;
                case 52:
                    return FONT_NAME_V2_HEADER1_NEUTRAL_BOLD.INSTANCE;
                case 53:
                    return FONT_NAME_V2_HEADER2_NEUTRAL_BLACK.INSTANCE;
                case 54:
                    return FONT_NAME_V2_HEADER2_NEUTRAL_BOLD.INSTANCE;
                case 55:
                    return FONT_NAME_V2_HEADER2_CONDENSED_BLACK.INSTANCE;
                case 56:
                    return FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD.INSTANCE;
                case 57:
                    return FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM.INSTANCE;
                case 58:
                    return FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK.INSTANCE;
                case 59:
                    return FONT_NAME_V2_BODY1_NEUTRAL_BLACK.INSTANCE;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    return FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM.INSTANCE;
                case 61:
                    return FONT_NAME_V2_BODY1_NEUTRAL_REGULAR.INSTANCE;
                case 62:
                    return FONT_NAME_V2_BODY1_CONDENSED_BLACK.INSTANCE;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    return FONT_NAME_V2_BODY1_CONDENSED_BOLD.INSTANCE;
                case 64:
                    return FONT_NAME_V2_BODY1_CONDENSED_MEDIUM.INSTANCE;
                case 65:
                    return FONT_NAME_V2_BODY2_NEUTRAL_BOLD.INSTANCE;
                case 66:
                    return FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM.INSTANCE;
                case 67:
                    return FONT_NAME_V2_BODY2_NEUTRAL_REGULAR.INSTANCE;
                case 68:
                    return FONT_NAME_V2_BODY2_CONDENSED_BLACK.INSTANCE;
                case 69:
                    return FONT_NAME_V2_BODY2_CONDENSED_BOLD.INSTANCE;
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    return FONT_NAME_V2_BODY2_CONDENSED_MEDIUM.INSTANCE;
                case 71:
                    return FONT_NAME_V2_BODY3_NEUTRAL_BLACK.INSTANCE;
                case 72:
                    return FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM.INSTANCE;
                case 73:
                    return FONT_NAME_V2_BODY3_NEUTRAL_REGULAR.INSTANCE;
                case 74:
                    return FONT_NAME_V2_BODY3_CONDENSED_BLACK.INSTANCE;
                case 75:
                    return FONT_NAME_V2_BODY3_CONDENSED_BOLD.INSTANCE;
                case 76:
                    return FONT_NAME_V2_BODY3_CONDENSED_MEDIUM.INSTANCE;
                case 77:
                    return FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK.INSTANCE;
                case 78:
                    return FONT_NAME_V2_CAPTION_NEUTRAL_BLACK.INSTANCE;
                case 79:
                    return FONT_NAME_V2_CAPTION_NEUTRAL_BOLD.INSTANCE;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    return FONT_NAME_V2_CAPTION_CONDENSED_BLACK.INSTANCE;
                case 81:
                    return FONT_NAME_V2_CAPTION_CONDENSED_BOLD.INSTANCE;
                case 82:
                    return FONT_NAME_V2_BODY3_NEUTRAL_BOLD.INSTANCE;
                case 83:
                    return FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED.INSTANCE;
                case 84:
                    return FONT_NAME_V2_BODY1_NEUTRAL_BOLD.INSTANCE;
                case 85:
                    return FONT_NAME_V2_HEADER1_CONDENSED_BLACK.INSTANCE;
                case 86:
                    return FONT_NAME_BODY_B3_BOLD.INSTANCE;
                case 87:
                    return FONT_NAME_V2_OVERLINE_MEDIUM.INSTANCE;
                case 88:
                    return FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD.INSTANCE;
                case 89:
                    return FONT_NAME_HEADER_H5_BLACK.INSTANCE;
                case 90:
                    return FONT_NAME_HEADER_H2_BIGGER.INSTANCE;
                case 91:
                    return FONT_NAME_HEADER_H3_BIGGER.INSTANCE;
                case 92:
                    return FONT_NAME_HEADER_H4_BIGGER.INSTANCE;
                case 93:
                    return FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM.INSTANCE;
                case 94:
                    return FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR.INSTANCE;
                case 95:
                    return FONT_NAME_SUBHEADING2_NEUTRAL_BLACK.INSTANCE;
                case 96:
                    return FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM.INSTANCE;
                case 97:
                    return FONT_NAME_SUBHEADING2_NEUTRAL_BOLD.INSTANCE;
                case 98:
                    return FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK.INSTANCE;
                case 99:
                    return FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM.INSTANCE;
                case 100:
                    return FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED.INSTANCE;
                case 101:
                    return FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD.INSTANCE;
                case 102:
                    return FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR.INSTANCE;
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    return FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK.INSTANCE;
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    return FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD.INSTANCE;
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    return FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM.INSTANCE;
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    return FONT_NAME_V2_BODY2_NEUTRAL_BLACK.INSTANCE;
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    return FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_ALL_CAPS_AC1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_ALL_CAPS_AC1 extends FontName {

        @NotNull
        public static final FONT_NAME_ALL_CAPS_AC1 INSTANCE = new FONT_NAME_ALL_CAPS_AC1();

        private FONT_NAME_ALL_CAPS_AC1() {
            super(29, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_ALL_CAPS_AC1);
        }

        public final int hashCode() {
            return -119021948;
        }

        public final String toString() {
            return "FONT_NAME_ALL_CAPS_AC1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_BLACK INSTANCE = new FONT_NAME_BLACK();

        private FONT_NAME_BLACK() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BLACK);
        }

        public final int hashCode() {
            return 1346863594;
        }

        public final String toString() {
            return "FONT_NAME_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B1_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B1_BOLD INSTANCE = new FONT_NAME_BODY_B1_BOLD();

        private FONT_NAME_BODY_B1_BOLD() {
            super(23, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B1_BOLD);
        }

        public final int hashCode() {
            return 10388109;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B1_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B1_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B1_MED extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B1_MED INSTANCE = new FONT_NAME_BODY_B1_MED();

        private FONT_NAME_BODY_B1_MED() {
            super(22, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B1_MED);
        }

        public final int hashCode() {
            return 970176676;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B1_MED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B1_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B1_REG extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B1_REG INSTANCE = new FONT_NAME_BODY_B1_REG();

        private FONT_NAME_BODY_B1_REG() {
            super(21, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B1_REG);
        }

        public final int hashCode() {
            return 970181484;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B1_REG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B2_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B2_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B2_BOLD INSTANCE = new FONT_NAME_BODY_B2_BOLD();

        private FONT_NAME_BODY_B2_BOLD() {
            super(26, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B2_BOLD);
        }

        public final int hashCode() {
            return 39017260;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B2_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B2_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B2_MED extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B2_MED INSTANCE = new FONT_NAME_BODY_B2_MED();

        private FONT_NAME_BODY_B2_MED() {
            super(25, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B2_MED);
        }

        public final int hashCode() {
            return 971100197;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B2_MED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B2_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B2_REG extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B2_REG INSTANCE = new FONT_NAME_BODY_B2_REG();

        private FONT_NAME_BODY_B2_REG() {
            super(24, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B2_REG);
        }

        public final int hashCode() {
            return 971105005;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B2_REG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B3_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_BODY_B3_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B3_BOLD INSTANCE = new FONT_NAME_BODY_B3_BOLD();

        private FONT_NAME_BODY_B3_BOLD() {
            super(86, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B3_BOLD);
        }

        public final int hashCode() {
            return 67646411;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B3_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B3_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B3_MED extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B3_MED INSTANCE = new FONT_NAME_BODY_B3_MED();

        private FONT_NAME_BODY_B3_MED() {
            super(28, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B3_MED);
        }

        public final int hashCode() {
            return 972023718;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B3_MED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BODY_B3_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BODY_B3_REG extends FontName {

        @NotNull
        public static final FONT_NAME_BODY_B3_REG INSTANCE = new FONT_NAME_BODY_B3_REG();

        private FONT_NAME_BODY_B3_REG() {
            super(27, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BODY_B3_REG);
        }

        public final int hashCode() {
            return 972028526;
        }

        public final String toString() {
            return "FONT_NAME_BODY_B3_REG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_BOLD INSTANCE = new FONT_NAME_BOLD();

        private FONT_NAME_BOLD() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BOLD);
        }

        public final int hashCode() {
            return -1342022886;
        }

        public final String toString() {
            return "FONT_NAME_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_BT2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BUTTON_BT2 extends FontName {

        @NotNull
        public static final FONT_NAME_BUTTON_BT2 INSTANCE = new FONT_NAME_BUTTON_BT2();

        private FONT_NAME_BUTTON_BT2() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BUTTON_BT2);
        }

        public final int hashCode() {
            return -280885144;
        }

        public final String toString() {
            return "FONT_NAME_BUTTON_BT2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_ACB_T1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BUTTON_TEXT_ACB_T1 extends FontName {

        @NotNull
        public static final FONT_NAME_BUTTON_TEXT_ACB_T1 INSTANCE = new FONT_NAME_BUTTON_TEXT_ACB_T1();

        private FONT_NAME_BUTTON_TEXT_ACB_T1() {
            super(30, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_ACB_T1);
        }

        public final int hashCode() {
            return 1082382390;
        }

        public final String toString() {
            return "FONT_NAME_BUTTON_TEXT_ACB_T1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_BT3;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT3 extends FontName {

        @NotNull
        public static final FONT_NAME_BUTTON_TEXT_BT3 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT3();

        private FONT_NAME_BUTTON_TEXT_BT3() {
            super(31, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT3);
        }

        public final int hashCode() {
            return 473347783;
        }

        public final String toString() {
            return "FONT_NAME_BUTTON_TEXT_BT3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_BT4;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT4 extends FontName {

        @NotNull
        public static final FONT_NAME_BUTTON_TEXT_BT4 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT4();

        private FONT_NAME_BUTTON_TEXT_BT4() {
            super(32, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT4);
        }

        public final int hashCode() {
            return 473347784;
        }

        public final String toString() {
            return "FONT_NAME_BUTTON_TEXT_BT4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_BUTTON_TEXT_BT5;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT5 extends FontName {

        @NotNull
        public static final FONT_NAME_BUTTON_TEXT_BT5 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT5();

        private FONT_NAME_BUTTON_TEXT_BT5() {
            super(33, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT5);
        }

        public final int hashCode() {
            return 473347785;
        }

        public final String toString() {
            return "FONT_NAME_BUTTON_TEXT_BT5";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_CAPTION_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_CAPTION_TEXT extends FontName {

        @NotNull
        public static final FONT_NAME_CAPTION_TEXT INSTANCE = new FONT_NAME_CAPTION_TEXT();

        private FONT_NAME_CAPTION_TEXT() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_CAPTION_TEXT);
        }

        public final int hashCode() {
            return 1707425691;
        }

        public final String toString() {
            return "FONT_NAME_CAPTION_TEXT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_CONDENSED_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_CONDENSED_BOLD INSTANCE = new FONT_NAME_CONDENSED_BOLD();

        private FONT_NAME_CONDENSED_BOLD() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_CONDENSED_BOLD);
        }

        public final int hashCode() {
            return -543153902;
        }

        public final String toString() {
            return "FONT_NAME_CONDENSED_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_CONDENSED_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_CONDENSED_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_CONDENSED_REGULAR INSTANCE = new FONT_NAME_CONDENSED_REGULAR();

        private FONT_NAME_CONDENSED_REGULAR() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_CONDENSED_REGULAR);
        }

        public final int hashCode() {
            return -931260977;
        }

        public final String toString() {
            return "FONT_NAME_CONDENSED_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_BODY_B1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_BODY_B1 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_BODY_B1 INSTANCE = new FONT_NAME_DISCOUNT_BODY_B1();

        private FONT_NAME_DISCOUNT_BODY_B1() {
            super(43, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_BODY_B1);
        }

        public final int hashCode() {
            return 258305027;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_BODY_B1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H1 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_HEADER_H1 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H1();

        private FONT_NAME_DISCOUNT_HEADER_H1() {
            super(35, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H1);
        }

        public final int hashCode() {
            return 1922724402;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_HEADER_H1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H2 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_HEADER_H2 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H2();

        private FONT_NAME_DISCOUNT_HEADER_H2() {
            super(37, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H2);
        }

        public final int hashCode() {
            return 1922724403;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_HEADER_H2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H3 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_HEADER_H3 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H3();

        private FONT_NAME_DISCOUNT_HEADER_H3() {
            super(38, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H3);
        }

        public final int hashCode() {
            return 1922724404;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_HEADER_H3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H4 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_HEADER_H4 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H4();

        private FONT_NAME_DISCOUNT_HEADER_H4() {
            super(39, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H4);
        }

        public final int hashCode() {
            return 1922724405;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_HEADER_H4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_INACTIVE extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_INACTIVE INSTANCE = new FONT_NAME_DISCOUNT_INACTIVE();

        private FONT_NAME_DISCOUNT_INACTIVE() {
            super(42, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_INACTIVE);
        }

        public final int hashCode() {
            return 2033230644;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_INACTIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_MAIN;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_MAIN extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_MAIN INSTANCE = new FONT_NAME_DISCOUNT_MAIN();

        private FONT_NAME_DISCOUNT_MAIN() {
            super(44, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_MAIN);
        }

        public final int hashCode() {
            return -612687614;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_MAIN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE INSTANCE = new FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE();

        private FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE() {
            super(41, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE);
        }

        public final int hashCode() {
            return 142341319;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL INSTANCE = new FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL();

        private FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL() {
            super(48, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL);
        }

        public final int hashCode() {
            return 149147283;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_TITLE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_ONE_TITLE_LARGE extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_ONE_TITLE_LARGE INSTANCE = new FONT_NAME_DISCOUNT_ONE_TITLE_LARGE();

        private FONT_NAME_DISCOUNT_ONE_TITLE_LARGE() {
            super(46, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_TITLE_LARGE);
        }

        public final int hashCode() {
            return -1915403534;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_ONE_TITLE_LARGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_ONE_TITLE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_ONE_TITLE_SMALL extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_ONE_TITLE_SMALL INSTANCE = new FONT_NAME_DISCOUNT_ONE_TITLE_SMALL();

        private FONT_NAME_DISCOUNT_ONE_TITLE_SMALL() {
            super(47, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_TITLE_SMALL);
        }

        public final int hashCode() {
            return -1908597570;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_ONE_TITLE_SMALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_SUBTEXT;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_SUBTEXT extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_SUBTEXT INSTANCE = new FONT_NAME_DISCOUNT_SUBTEXT();

        private FONT_NAME_DISCOUNT_SUBTEXT() {
            super(45, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUBTEXT);
        }

        public final int hashCode() {
            return -1664246940;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_SUBTEXT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_SUB_HEADER_S1 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_SUB_HEADER_S1 INSTANCE = new FONT_NAME_DISCOUNT_SUB_HEADER_S1();

        private FONT_NAME_DISCOUNT_SUB_HEADER_S1() {
            super(36, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUB_HEADER_S1);
        }

        public final int hashCode() {
            return 805405864;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_SUB_HEADER_S1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_DISCOUNT_SUB_HEADER_S2 extends FontName {

        @NotNull
        public static final FONT_NAME_DISCOUNT_SUB_HEADER_S2 INSTANCE = new FONT_NAME_DISCOUNT_SUB_HEADER_S2();

        private FONT_NAME_DISCOUNT_SUB_HEADER_S2() {
            super(40, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUB_HEADER_S2);
        }

        public final int hashCode() {
            return 805405865;
        }

        public final String toString() {
            return "FONT_NAME_DISCOUNT_SUB_HEADER_S2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_EXTRA_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_EXTRA_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_EXTRA_BOLD INSTANCE = new FONT_NAME_EXTRA_BOLD();

        private FONT_NAME_EXTRA_BOLD() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_EXTRA_BOLD);
        }

        public final int hashCode() {
            return 136178249;
        }

        public final String toString() {
            return "FONT_NAME_EXTRA_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H1 extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H1 INSTANCE = new FONT_NAME_HEADER_H1();

        private FONT_NAME_HEADER_H1() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H1);
        }

        public final int hashCode() {
            return -1619403674;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H2 extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H2 INSTANCE = new FONT_NAME_HEADER_H2();

        private FONT_NAME_HEADER_H2() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H2);
        }

        public final int hashCode() {
            return -1619403673;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H2_BIGGER;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H2_BIGGER extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H2_BIGGER INSTANCE = new FONT_NAME_HEADER_H2_BIGGER();

        private FONT_NAME_HEADER_H2_BIGGER() {
            super(90, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H2_BIGGER);
        }

        public final int hashCode() {
            return 449156396;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H2_BIGGER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H3 extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H3 INSTANCE = new FONT_NAME_HEADER_H3();

        private FONT_NAME_HEADER_H3() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H3);
        }

        public final int hashCode() {
            return -1619403672;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3_BIGGER;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H3_BIGGER extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H3_BIGGER INSTANCE = new FONT_NAME_HEADER_H3_BIGGER();

        private FONT_NAME_HEADER_H3_BIGGER() {
            super(91, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H3_BIGGER);
        }

        public final int hashCode() {
            return -2103000565;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H3_BIGGER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3_MED;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H3_MED extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H3_MED INSTANCE = new FONT_NAME_HEADER_H3_MED();

        private FONT_NAME_HEADER_H3_MED() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H3_MED);
        }

        public final int hashCode() {
            return 1561444693;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H3_MED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H3_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H3_REG extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H3_REG INSTANCE = new FONT_NAME_HEADER_H3_REG();

        private FONT_NAME_HEADER_H3_REG() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H3_REG);
        }

        public final int hashCode() {
            return 1561449501;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H3_REG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H4 extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H4 INSTANCE = new FONT_NAME_HEADER_H4();

        private FONT_NAME_HEADER_H4() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H4);
        }

        public final int hashCode() {
            return -1619403671;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H4";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H4_BIGGER;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H4_BIGGER extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H4_BIGGER INSTANCE = new FONT_NAME_HEADER_H4_BIGGER();

        private FONT_NAME_HEADER_H4_BIGGER() {
            super(92, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H4_BIGGER);
        }

        public final int hashCode() {
            return -360190230;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H4_BIGGER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H5;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H5 extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H5 INSTANCE = new FONT_NAME_HEADER_H5();

        private FONT_NAME_HEADER_H5() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H5);
        }

        public final int hashCode() {
            return -1619403670;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H5";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_HEADER_H5_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_HEADER_H5_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_HEADER_H5_BLACK INSTANCE = new FONT_NAME_HEADER_H5_BLACK();

        private FONT_NAME_HEADER_H5_BLACK() {
            super(89, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_HEADER_H5_BLACK);
        }

        public final int hashCode() {
            return -925147190;
        }

        public final String toString() {
            return "FONT_NAME_HEADER_H5_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_INVALID extends FontName {

        @NotNull
        public static final FONT_NAME_INVALID INSTANCE = new FONT_NAME_INVALID();

        private FONT_NAME_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_INVALID);
        }

        public final int hashCode() {
            return -750055134;
        }

        public final String toString() {
            return "FONT_NAME_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_LIGHT extends FontName {

        @NotNull
        public static final FONT_NAME_LIGHT INSTANCE = new FONT_NAME_LIGHT();

        private FONT_NAME_LIGHT() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_LIGHT);
        }

        public final int hashCode() {
            return 1356015361;
        }

        public final String toString() {
            return "FONT_NAME_LIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_MEDIUM INSTANCE = new FONT_NAME_MEDIUM();

        private FONT_NAME_MEDIUM() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_MEDIUM);
        }

        public final int hashCode() {
            return -888350006;
        }

        public final String toString() {
            return "FONT_NAME_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK INSTANCE = new FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK();

        private FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK() {
            super(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return -747517114;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_BIG_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD INSTANCE = new FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD();

        private FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD() {
            super(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -1409583554;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_BIG_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK INSTANCE = new FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK();

        private FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK() {
            super(98, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 2040299405;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD INSTANCE = new FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD();

        private FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD() {
            super(101, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -1458201321;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED INSTANCE = new FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED();

        private FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED() {
            super(100, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED);
        }

        public final int hashCode() {
            return -2036143034;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM();

        private FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM() {
            super(99, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return -866676345;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR();

        private FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR() {
            super(102, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR);
        }

        public final int hashCode() {
            return -951492694;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL extends FontName {

        @NotNull
        public static final FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL INSTANCE = new FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL();

        private FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL() {
            super(PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL);
        }

        public final int hashCode() {
            return -1621829072;
        }

        public final String toString() {
            return "FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_REGULAR INSTANCE = new FONT_NAME_REGULAR();

        private FONT_NAME_REGULAR() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_REGULAR);
        }

        public final int hashCode() {
            return -1623376185;
        }

        public final String toString() {
            return "FONT_NAME_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SEMI_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class FONT_NAME_SEMI_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_SEMI_BOLD INSTANCE = new FONT_NAME_SEMI_BOLD();

        private FONT_NAME_SEMI_BOLD() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_SEMI_BOLD);
        }

        public final int hashCode() {
            return -2094758591;
        }

        public final String toString() {
            return "FONT_NAME_SEMI_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUBHEADING2_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_SUBHEADING2_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_SUBHEADING2_NEUTRAL_BLACK INSTANCE = new FONT_NAME_SUBHEADING2_NEUTRAL_BLACK();

        private FONT_NAME_SUBHEADING2_NEUTRAL_BLACK() {
            super(95, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_SUBHEADING2_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return -800836477;
        }

        public final String toString() {
            return "FONT_NAME_SUBHEADING2_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUBHEADING2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_SUBHEADING2_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_SUBHEADING2_NEUTRAL_BOLD INSTANCE = new FONT_NAME_SUBHEADING2_NEUTRAL_BOLD();

        private FONT_NAME_SUBHEADING2_NEUTRAL_BOLD() {
            super(97, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_SUBHEADING2_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return 1221095777;
        }

        public final String toString() {
            return "FONT_NAME_SUBHEADING2_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM();

        private FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM() {
            super(96, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 1252424529;
        }

        public final String toString() {
            return "FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUB_HEADER_S1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_SUB_HEADER_S1_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_SUB_HEADER_S1_BOLD INSTANCE = new FONT_NAME_SUB_HEADER_S1_BOLD();

        private FONT_NAME_SUB_HEADER_S1_BOLD() {
            super(20, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_SUB_HEADER_S1_BOLD);
        }

        public final int hashCode() {
            return -233054200;
        }

        public final String toString() {
            return "FONT_NAME_SUB_HEADER_S1_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_SUB_HEADER_S1_REG;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_SUB_HEADER_S1_REG extends FontName {

        @NotNull
        public static final FONT_NAME_SUB_HEADER_S1_REG INSTANCE = new FONT_NAME_SUB_HEADER_S1_REG();

        private FONT_NAME_SUB_HEADER_S1_REG() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_SUB_HEADER_S1_REG);
        }

        public final int hashCode() {
            return -423144815;
        }

        public final String toString() {
            return "FONT_NAME_SUB_HEADER_S1_REG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_TAG_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_TAG_TEXT extends FontName {

        @NotNull
        public static final FONT_NAME_TAG_TEXT INSTANCE = new FONT_NAME_TAG_TEXT();

        private FONT_NAME_TAG_TEXT() {
            super(34, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_TAG_TEXT);
        }

        public final int hashCode() {
            return 1160029415;
        }

        public final String toString() {
            return "FONT_NAME_TAG_TEXT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_BODY1_CONDENSED_BLACK();

        private FONT_NAME_V2_BODY1_CONDENSED_BLACK() {
            super(62, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return 1233418217;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_CONDENSED_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_CONDENSED_BOLD INSTANCE = new FONT_NAME_V2_BODY1_CONDENSED_BOLD();

        private FONT_NAME_V2_BODY1_CONDENSED_BOLD() {
            super(63, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_CONDENSED_BOLD);
        }

        public final int hashCode() {
            return 39790907;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_CONDENSED_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_CONDENSED_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_CONDENSED_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_CONDENSED_MEDIUM INSTANCE = new FONT_NAME_V2_BODY1_CONDENSED_MEDIUM();

        private FONT_NAME_V2_BODY1_CONDENSED_MEDIUM() {
            super(64, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_CONDENSED_MEDIUM);
        }

        public final int hashCode() {
            return -110189397;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_CONDENSED_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_BODY1_NEUTRAL_BLACK();

        private FONT_NAME_V2_BODY1_NEUTRAL_BLACK() {
            super(59, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return -1481832183;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_BODY1_NEUTRAL_BOLD();

        private FONT_NAME_V2_BODY1_NEUTRAL_BOLD() {
            super(84, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -1571818469;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM();

        private FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM() {
            super(60, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 1616394123;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY1_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY1_NEUTRAL_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY1_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_BODY1_NEUTRAL_REGULAR();

        private FONT_NAME_V2_BODY1_NEUTRAL_REGULAR() {
            super(61, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY1_NEUTRAL_REGULAR);
        }

        public final int hashCode() {
            return -1285719514;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY1_NEUTRAL_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_BODY2_CONDENSED_BLACK();

        private FONT_NAME_V2_BODY2_CONDENSED_BLACK() {
            super(68, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return -1708239382;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_CONDENSED_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_CONDENSED_BOLD INSTANCE = new FONT_NAME_V2_BODY2_CONDENSED_BOLD();

        private FONT_NAME_V2_BODY2_CONDENSED_BOLD() {
            super(69, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_CONDENSED_BOLD);
        }

        public final int hashCode() {
            return -470743270;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_CONDENSED_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_CONDENSED_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_CONDENSED_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_CONDENSED_MEDIUM INSTANCE = new FONT_NAME_V2_BODY2_CONDENSED_MEDIUM();

        private FONT_NAME_V2_BODY2_CONDENSED_MEDIUM() {
            super(70, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_CONDENSED_MEDIUM);
        }

        public final int hashCode() {
            return -1107261750;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_CONDENSED_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_BLACK();

        private FONT_NAME_V2_BODY2_NEUTRAL_BLACK() {
            super(PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 25719626;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_BOLD();

        private FONT_NAME_V2_BODY2_NEUTRAL_BOLD() {
            super(65, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -2077377094;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM();

        private FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM() {
            super(66, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 1105859946;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY2_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY2_NEUTRAL_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY2_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_BODY2_NEUTRAL_REGULAR();

        private FONT_NAME_V2_BODY2_NEUTRAL_REGULAR() {
            super(67, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY2_NEUTRAL_REGULAR);
        }

        public final int hashCode() {
            return 67590183;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY2_NEUTRAL_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_BODY3_CONDENSED_BLACK();

        private FONT_NAME_V2_BODY3_CONDENSED_BLACK() {
            super(74, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return -354929685;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_CONDENSED_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_CONDENSED_BOLD INSTANCE = new FONT_NAME_V2_BODY3_CONDENSED_BOLD();

        private FONT_NAME_V2_BODY3_CONDENSED_BOLD() {
            super(75, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_CONDENSED_BOLD);
        }

        public final int hashCode() {
            return -981277447;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_CONDENSED_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_CONDENSED_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_CONDENSED_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_CONDENSED_MEDIUM INSTANCE = new FONT_NAME_V2_BODY3_CONDENSED_MEDIUM();

        private FONT_NAME_V2_BODY3_CONDENSED_MEDIUM() {
            super(76, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_CONDENSED_MEDIUM);
        }

        public final int hashCode() {
            return -2104334103;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_CONDENSED_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_BLACK();

        private FONT_NAME_V2_BODY3_NEUTRAL_BLACK() {
            super(71, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 1533271435;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_BOLD();

        private FONT_NAME_V2_BODY3_NEUTRAL_BOLD() {
            super(82, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return 1712031577;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM();

        private FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM() {
            super(72, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 595325769;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_BODY3_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_BODY3_NEUTRAL_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_V2_BODY3_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_BODY3_NEUTRAL_REGULAR();

        private FONT_NAME_V2_BODY3_NEUTRAL_REGULAR() {
            super(73, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_BODY3_NEUTRAL_REGULAR);
        }

        public final int hashCode() {
            return 1420899880;
        }

        public final String toString() {
            return "FONT_NAME_V2_BODY3_NEUTRAL_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_CAPTION_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_CAPTION_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_CAPTION_CONDENSED_BLACK();

        private FONT_NAME_V2_CAPTION_CONDENSED_BLACK() {
            super(80, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_CAPTION_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return -1766463392;
        }

        public final String toString() {
            return "FONT_NAME_V2_CAPTION_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_CAPTION_CONDENSED_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_CAPTION_CONDENSED_BOLD INSTANCE = new FONT_NAME_V2_CAPTION_CONDENSED_BOLD();

        private FONT_NAME_V2_CAPTION_CONDENSED_BOLD() {
            super(81, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_CAPTION_CONDENSED_BOLD);
        }

        public final int hashCode() {
            return -611168796;
        }

        public final String toString() {
            return "FONT_NAME_V2_CAPTION_CONDENSED_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_CAPTION_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_CAPTION_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_CAPTION_NEUTRAL_BLACK();

        private FONT_NAME_V2_CAPTION_NEUTRAL_BLACK() {
            super(78, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_CAPTION_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 1822305088;
        }

        public final String toString() {
            return "FONT_NAME_V2_CAPTION_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_CAPTION_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_CAPTION_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_CAPTION_NEUTRAL_BOLD();

        private FONT_NAME_V2_CAPTION_NEUTRAL_BOLD() {
            super(79, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_CAPTION_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -1742328060;
        }

        public final String toString() {
            return "FONT_NAME_V2_CAPTION_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM();

        private FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM() {
            super(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 965434420;
        }

        public final String toString() {
            return "FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER1_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HEADER1_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HEADER1_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_HEADER1_CONDENSED_BLACK();

        private FONT_NAME_V2_HEADER1_CONDENSED_BLACK() {
            super(85, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HEADER1_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return -528547362;
        }

        public final String toString() {
            return "FONT_NAME_V2_HEADER1_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER1_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HEADER1_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HEADER1_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_HEADER1_NEUTRAL_BLACK();

        private FONT_NAME_V2_HEADER1_NEUTRAL_BLACK() {
            super(51, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HEADER1_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 674991166;
        }

        public final String toString() {
            return "FONT_NAME_V2_HEADER1_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER1_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HEADER1_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HEADER1_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_HEADER1_NEUTRAL_BOLD();

        private FONT_NAME_V2_HEADER1_NEUTRAL_BOLD() {
            super(52, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HEADER1_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -1225148858;
        }

        public final String toString() {
            return "FONT_NAME_V2_HEADER1_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER2_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HEADER2_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HEADER2_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_HEADER2_CONDENSED_BLACK();

        private FONT_NAME_V2_HEADER2_CONDENSED_BLACK() {
            super(55, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HEADER2_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return 824762335;
        }

        public final String toString() {
            return "FONT_NAME_V2_HEADER2_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER2_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HEADER2_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HEADER2_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_HEADER2_NEUTRAL_BLACK();

        private FONT_NAME_V2_HEADER2_NEUTRAL_BLACK() {
            super(53, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HEADER2_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return -2112424321;
        }

        public final String toString() {
            return "FONT_NAME_V2_HEADER2_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HEADER2_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HEADER2_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HEADER2_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_HEADER2_NEUTRAL_BOLD();

        private FONT_NAME_V2_HEADER2_NEUTRAL_BOLD() {
            super(54, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HEADER2_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -1730707483;
        }

        public final String toString() {
            return "FONT_NAME_V2_HEADER2_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HERO_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HERO_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HERO_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_HERO_NEUTRAL_BLACK();

        private FONT_NAME_V2_HERO_NEUTRAL_BLACK() {
            super(49, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HERO_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 346667600;
        }

        public final String toString() {
            return "FONT_NAME_V2_HERO_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_HERO_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_HERO_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_HERO_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_HERO_NEUTRAL_BOLD();

        private FONT_NAME_V2_HERO_NEUTRAL_BOLD() {
            super(50, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_HERO_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -404455948;
        }

        public final String toString() {
            return "FONT_NAME_V2_HERO_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_OVERLINE_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_OVERLINE_MEDIUM INSTANCE = new FONT_NAME_V2_OVERLINE_MEDIUM();

        private FONT_NAME_V2_OVERLINE_MEDIUM() {
            super(87, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_MEDIUM);
        }

        public final int hashCode() {
            return 1221895422;
        }

        public final String toString() {
            return "FONT_NAME_V2_OVERLINE_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK();

        private FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK() {
            super(77, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK);
        }

        public final int hashCode() {
            return 1116753310;
        }

        public final String toString() {
            return "FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD();

        private FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD() {
            super(88, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return -933803802;
        }

        public final String toString() {
            return "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED extends FontName {

        @NotNull
        public static final FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED();

        private FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED() {
            super(83, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED);
        }

        public final int hashCode() {
            return 1414408599;
        }

        public final String toString() {
            return "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM();

        private FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM() {
            super(93, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 568165782;
        }

        public final String toString() {
            return "FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR extends FontName {

        @NotNull
        public static final FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR();

        private FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR() {
            super(94, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR);
        }

        public final int hashCode() {
            return 578940283;
        }

        public final String toString() {
            return "FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK extends FontName {

        @NotNull
        public static final FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK INSTANCE = new FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK();

        private FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK() {
            super(58, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK);
        }

        public final int hashCode() {
            return -965034935;
        }

        public final String toString() {
            return "FONT_NAME_V2_SUBHEADING1_CONDENSED_BLACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD extends FontName {

        @NotNull
        public static final FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD();

        private FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD() {
            super(56, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD);
        }

        public final int hashCode() {
            return 45550523;
        }

        public final String toString() {
            return "FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM extends FontName {

        @NotNull
        public static final FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM();

        private FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM() {
            super(57, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM);
        }

        public final int hashCode() {
            return 1129834283;
        }

        public final String toString() {
            return "FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FontName$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FontName {
        public final int b;

        public Unrecognized(int i2) {
            super(i2, null);
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
        }

        @Override // com.swiggy.gandalf.widgets.v2.FontName, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26736a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FontName(int i2) {
        this.f26731a = i2;
    }

    @NotNull
    public static final FontName fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26736a() {
        return this.f26731a;
    }

    public /* synthetic */ FontName(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
