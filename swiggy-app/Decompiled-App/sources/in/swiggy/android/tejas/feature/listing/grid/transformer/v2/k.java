package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfo;
import com.swiggy.gandalf.widgets.v2.ProgressBar;
import com.swiggy.gandalf.widgets.v2.ProgressBarConfig;
import com.swiggy.gandalf.widgets.v2.RefreshConfig;
import com.swiggy.gandalf.widgets.v2.ThemeDropWidget;
import com.swiggy.gandalf.widgets.v2.TimerInfo;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.CardRefreshInfo;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.CardRefreshProgressBarConfig;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.EndAction;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public k(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x028f  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DynamicInfoV2 transform(com.swiggy.gandalf.widgets.v2.DynamicInfoV2 dynamicInfoV2) {
        DynamicValue imageInfo;
        ImageInfo image_info;
        ImageInfo image_info2;
        ProgressBar progressBar;
        TimerInfo timerInfo;
        EndAction popUp;
        EndAction cardRefresh;
        ProgressBarConfig progress_bar_config;
        Cta cta;
        dynamicInfoV2.getClass();
        com.swiggy.gandalf.widgets.v2.DynamicValue dynamic_value = dynamicInfoV2.getDynamic_value();
        if (dynamic_value == null) {
            return null;
        }
        if (dynamic_value.getValue_() != null) {
            com.swiggy.gandalf.widgets.v2.DynamicValue dynamic_value2 = dynamicInfoV2.getDynamic_value();
            String value_ = dynamic_value2 != null ? dynamic_value2.getValue_() : null;
            imageInfo = new DynamicValue.Value(value_ != null ? value_ : "");
        } else if (dynamic_value.getTimer_info() != null) {
            com.swiggy.gandalf.widgets.v2.DynamicValue dynamic_value3 = dynamicInfoV2.getDynamic_value();
            if (dynamic_value3 == null || (timerInfo = dynamic_value3.getTimer_info()) == null) {
                timerInfo = new TimerInfo(null, null, null, 7, null);
            }
            com.swiggy.gandalf.widgets.v2.EndAction end_action = timerInfo.getEnd_action();
            if (end_action == null) {
                imageInfo = new DynamicValue.Timer(new in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.TimerInfo(timerInfo.getEnd_time(), EndAction.None.INSTANCE));
            } else {
                if (end_action.getCta() != null) {
                    in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
                    Cta cta2 = end_action.getCta();
                    if (cta2 == null) {
                        cta2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                    }
                    CTA cta3 = (CTA) cVar.transform(cta2);
                    popUp = cta3 != null ? new EndAction.Navigation(cta3) : null;
                } else if (end_action.getPopup_info() != null) {
                    ThemeDropWidget.PopupInfo popup_info = end_action.getPopup_info();
                    String title = popup_info != null ? popup_info.getTitle() : null;
                    if (title == null) {
                        title = "";
                    }
                    ThemeDropWidget.PopupInfo popup_info2 = end_action.getPopup_info();
                    String sub_title = popup_info2 != null ? popup_info2.getSub_title() : null;
                    if (sub_title == null) {
                        sub_title = "";
                    }
                    in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
                    ThemeDropWidget.PopupInfo popup_info3 = end_action.getPopup_info();
                    if (popup_info3 == null || (cta = popup_info3.getCta()) == null) {
                        cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                    }
                    CTA cta4 = (CTA) cVar2.transform(cta);
                    ThemeDropWidget.PopupInfo popup_info4 = end_action.getPopup_info();
                    String image_id = popup_info4 != null ? popup_info4.getImage_id() : null;
                    popUp = new EndAction.PopUp(new PopupInfo(title, image_id != null ? image_id : "", sub_title, cta4));
                } else if (end_action.getRemove_widget() != null) {
                    popUp = Intrinsics.e(end_action.getRemove_widget(), Boolean.TRUE) ? EndAction.RemoveWidget.INSTANCE : EndAction.None.INSTANCE;
                } else if (end_action.getScreen_refresh() != null) {
                    popUp = Intrinsics.e(end_action.getScreen_refresh(), Boolean.TRUE) ? EndAction.ScreenRefresh.INSTANCE : EndAction.None.INSTANCE;
                } else {
                    if (end_action.getScreen_refresh_config() != null) {
                        RefreshConfig screen_refresh_config = end_action.getScreen_refresh_config();
                        String placeholder_key = screen_refresh_config != null ? screen_refresh_config.getPlaceholder_key() : null;
                        if (placeholder_key == null) {
                            placeholder_key = "";
                        }
                        RefreshConfig screen_refresh_config2 = end_action.getScreen_refresh_config();
                        String lottie_url = screen_refresh_config2 != null ? screen_refresh_config2.getLottie_url() : null;
                        if (lottie_url == null) {
                            lottie_url = "";
                        }
                        RefreshConfig screen_refresh_config3 = end_action.getScreen_refresh_config();
                        String endpoint = screen_refresh_config3 != null ? screen_refresh_config3.getEndpoint() : null;
                        cardRefresh = new EndAction.StaggeredScreenRefresh(new StaggeredRefreshInfo(placeholder_key, lottie_url, endpoint != null ? endpoint : ""));
                    } else if (end_action.getWidget_refresh_config() != null) {
                        RefreshConfig widget_refresh_config = end_action.getWidget_refresh_config();
                        String placeholder_key2 = widget_refresh_config != null ? widget_refresh_config.getPlaceholder_key() : null;
                        if (placeholder_key2 == null) {
                            placeholder_key2 = "";
                        }
                        RefreshConfig widget_refresh_config2 = end_action.getWidget_refresh_config();
                        String lottie_url2 = widget_refresh_config2 != null ? widget_refresh_config2.getLottie_url() : null;
                        if (lottie_url2 == null) {
                            lottie_url2 = "";
                        }
                        RefreshConfig widget_refresh_config3 = end_action.getWidget_refresh_config();
                        String endpoint2 = widget_refresh_config3 != null ? widget_refresh_config3.getEndpoint() : null;
                        cardRefresh = new EndAction.StaggeredWidgetRefresh(new StaggeredRefreshInfo(placeholder_key2, lottie_url2, endpoint2 != null ? endpoint2 : ""));
                    } else if (end_action.getCard_refresh_config() != null) {
                        RefreshConfig card_refresh_config = end_action.getCard_refresh_config();
                        String endpoint3 = card_refresh_config != null ? card_refresh_config.getEndpoint() : null;
                        cardRefresh = new EndAction.CardRefresh(new CardRefreshInfo(endpoint3 != null ? endpoint3 : "", card_refresh_config != null ? card_refresh_config.getImage_url() : null, (card_refresh_config == null || (progress_bar_config = card_refresh_config.getProgress_bar_config()) == null) ? null : new CardRefreshProgressBarConfig(progress_bar_config.getText(), progress_bar_config.getText_color(), progress_bar_config.getProgress_bar_color(), progress_bar_config.getProgress_bar_bg_color())));
                    } else {
                        popUp = EndAction.None.INSTANCE;
                    }
                    popUp = cardRefresh;
                }
                if (popUp == null) {
                    imageInfo = null;
                } else {
                    imageInfo = new DynamicValue.Timer(new in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.TimerInfo(timerInfo.getEnd_time(), popUp));
                }
            }
        } else if (dynamic_value.getProgress_bar() != null) {
            com.swiggy.gandalf.widgets.v2.DynamicValue dynamic_value4 = dynamicInfoV2.getDynamic_value();
            if (dynamic_value4 == null || (progressBar = dynamic_value4.getProgress_bar()) == null) {
                progressBar = new ProgressBar(0, 0, null, 7, null);
            }
            imageInfo = new DynamicValue.Progress(new in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.ProgressBar(progressBar.getCurrent_count(), progressBar.getTotal_count()));
        } else if (dynamic_value.getImage_info() != null) {
            com.swiggy.gandalf.widgets.v2.DynamicValue dynamic_value5 = dynamicInfoV2.getDynamic_value();
            String image_id2 = (dynamic_value5 == null || (image_info2 = dynamic_value5.getImage_info()) == null) ? null : image_info2.getImage_id();
            String str = image_id2 != null ? image_id2 : "";
            com.swiggy.gandalf.widgets.v2.DynamicValue dynamic_value6 = dynamicInfoV2.getDynamic_value();
            imageInfo = new DynamicValue.ImageInfo(str, (dynamic_value6 == null || (image_info = dynamic_value6.getImage_info()) == null) ? 0 : image_info.getCorner_radius());
        } else {
            imageInfo = null;
        }
        if (imageInfo == null) {
            return null;
        }
        return new DynamicInfoV2(dynamicInfoV2.getKey(), imageInfo);
    }
}
