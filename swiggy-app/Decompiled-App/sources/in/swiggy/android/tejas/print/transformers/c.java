package in.swiggy.android.tejas.print.transformers;

import com.swiggy.im.v1.DocumentInfo;
import com.swiggy.im.v1.InlineConfig;
import com.swiggy.im.v1.ItemInfo;
import com.swiggy.im.v1.PrintPreviewConfig;
import com.swiggy.im.v1.PrintPreviewConfigItem;
import com.swiggy.im.v1.PrintPreviewDocument;
import com.swiggy.im.v1.SelectionGroup;
import com.swiggy.im.v1.SelectionOption;
import com.swiggy.im.v1.StepperConfig;
import com.swiggy.im.v1.ToggleConfig;
import in.swiggy.android.tejas.print.data.f;
import in.swiggy.android.tejas.print.data.g;
import in.swiggy.android.tejas.print.data.h;
import in.swiggy.android.tejas.print.data.i;
import in.swiggy.android.tejas.print.data.n;
import in.swiggy.android.tejas.print.data.o;
import in.swiggy.android.tejas.print.data.x;
import in.swiggy.android.tejas.print.data.y;
import in.swiggy.android.tejas.print.data.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<PrintPreviewConfigItem> configs;
        f hVar;
        ToggleConfig toggle;
        StepperConfig stepper;
        StepperConfig stepper2;
        StepperConfig stepper3;
        List<SelectionOption> options;
        PrintPreviewDocument printPreviewDocument = (PrintPreviewDocument) obj;
        printPreviewDocument.getClass();
        if (printPreviewDocument.equals(new PrintPreviewDocument(null, null, null, null, 15, null))) {
            return null;
        }
        DocumentInfo document_info = printPreviewDocument.getDocument_info();
        String doc_id = document_info != null ? document_info.getDoc_id() : null;
        String str = doc_id == null ? "" : doc_id;
        ItemInfo item_info = printPreviewDocument.getItem_info();
        String sku_id = item_info != null ? item_info.getSku_id() : null;
        String str2 = sku_id == null ? "" : sku_id;
        ItemInfo item_info2 = printPreviewDocument.getItem_info();
        String spin_id = item_info2 != null ? item_info2.getSpin_id() : null;
        String str3 = spin_id == null ? "" : spin_id;
        ItemInfo item_info3 = printPreviewDocument.getItem_info();
        String product_id = item_info3 != null ? item_info3.getProduct_id() : null;
        String str4 = product_id == null ? "" : product_id;
        ItemInfo item_info4 = printPreviewDocument.getItem_info();
        String pod_id = item_info4 != null ? item_info4.getPod_id() : null;
        o oVar = new o(str, str2, str3, str4, pod_id == null ? "" : pod_id);
        DocumentInfo document_info2 = printPreviewDocument.getDocument_info();
        String doc_id2 = document_info2 != null ? document_info2.getDoc_id() : null;
        if (doc_id2 == null) {
            doc_id2 = "";
        }
        DocumentInfo document_info3 = printPreviewDocument.getDocument_info();
        String thumbnail_url = document_info3 != null ? document_info3.getThumbnail_url() : null;
        DocumentInfo document_info4 = printPreviewDocument.getDocument_info();
        String name = document_info4 != null ? document_info4.getName() : null;
        if (name == null) {
            name = "";
        }
        DocumentInfo document_info5 = printPreviewDocument.getDocument_info();
        i iVar = new i(doc_id2, thumbnail_url, name, oVar, document_info5 != null ? document_info5.getPage_count() : 0);
        ArrayList arrayList = new ArrayList();
        PrintPreviewConfig print_preview_config = printPreviewDocument.getPrint_preview_config();
        if (print_preview_config != null && (configs = print_preview_config.getConfigs()) != null) {
            for (PrintPreviewConfigItem printPreviewConfigItem : configs) {
                if (printPreviewConfigItem.getInline_config() != null) {
                    InlineConfig inline_config = printPreviewConfigItem.getInline_config();
                    if ((inline_config != null ? inline_config.getStepper() : null) != null) {
                        InlineConfig inline_config2 = printPreviewConfigItem.getInline_config();
                        int current_value = (inline_config2 == null || (stepper3 = inline_config2.getStepper()) == null) ? 0 : stepper3.getCurrent_value();
                        InlineConfig inline_config3 = printPreviewConfigItem.getInline_config();
                        int min_value = (inline_config3 == null || (stepper2 = inline_config3.getStepper()) == null) ? 0 : stepper2.getMin_value();
                        InlineConfig inline_config4 = printPreviewConfigItem.getInline_config();
                        hVar = new g(current_value, min_value, (inline_config4 == null || (stepper = inline_config4.getStepper()) == null) ? 0 : stepper.getMax_value());
                    } else {
                        InlineConfig inline_config5 = printPreviewConfigItem.getInline_config();
                        if ((inline_config5 != null ? inline_config5.getToggle() : null) != null) {
                            InlineConfig inline_config6 = printPreviewConfigItem.getInline_config();
                            hVar = new h((inline_config6 == null || (toggle = inline_config6.getToggle()) == null) ? false : toggle.getIs_enabled());
                        } else {
                            hVar = f.a.INSTANCE;
                        }
                    }
                    InlineConfig inline_config7 = printPreviewConfigItem.getInline_config();
                    String id = inline_config7 != null ? inline_config7.getId() : null;
                    if (id == null) {
                        id = "";
                    }
                    InlineConfig inline_config8 = printPreviewConfigItem.getInline_config();
                    String title = inline_config8 != null ? inline_config8.getTitle() : null;
                    if (title == null) {
                        title = "";
                    }
                    InlineConfig inline_config9 = printPreviewConfigItem.getInline_config();
                    String description = inline_config9 != null ? inline_config9.getDescription() : null;
                    if (description == null) {
                        description = "";
                    }
                    arrayList.add(new n(id, title, description, hVar));
                } else if (printPreviewConfigItem.getSelection_group() != null) {
                    ArrayList arrayList2 = new ArrayList();
                    SelectionGroup selection_group = printPreviewConfigItem.getSelection_group();
                    if (selection_group != null && (options = selection_group.getOptions()) != null) {
                        for (SelectionOption selectionOption : options) {
                            SelectionGroup selection_group2 = printPreviewConfigItem.getSelection_group();
                            String id2 = selection_group2 != null ? selection_group2.getId() : null;
                            if (id2 == null) {
                                id2 = "";
                            }
                            arrayList2.add(new z(id2, selectionOption.getValue_(), selectionOption.getText(), selectionOption.getSubtext(), selectionOption.getSelected_border_color(), selectionOption.getIcon(), selectionOption.getSelected_icon(), selectionOption.getIs_selected()));
                        }
                    }
                    SelectionGroup selection_group3 = printPreviewConfigItem.getSelection_group();
                    String id3 = selection_group3 != null ? selection_group3.getId() : null;
                    if (id3 == null) {
                        id3 = "";
                    }
                    SelectionGroup selection_group4 = printPreviewConfigItem.getSelection_group();
                    String title2 = selection_group4 != null ? selection_group4.getTitle() : null;
                    if (title2 == null) {
                        title2 = "";
                    }
                    arrayList.add(new y(id3, title2, arrayList2));
                }
            }
        }
        return new x(iVar, oVar, arrayList);
    }
}
