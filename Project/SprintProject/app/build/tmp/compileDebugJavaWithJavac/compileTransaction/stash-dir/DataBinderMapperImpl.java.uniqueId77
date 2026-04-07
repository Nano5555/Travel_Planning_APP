package com.example.sprintproject;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.example.sprintproject.databinding.ActivityAccommodationsBindingImpl;
import com.example.sprintproject.databinding.ActivityDestinationScreenBindingImpl;
import com.example.sprintproject.databinding.ActivityDiningEstablishmentsScreenBindingImpl;
import com.example.sprintproject.databinding.ActivityLogisticsScreenBindingImpl;
import com.example.sprintproject.databinding.ActivityTravelCommunityBindingImpl;
import com.example.sprintproject.databinding.CreateAccountScreenBindingImpl;
import com.example.sprintproject.databinding.LoginScreenBindingImpl;
import com.example.sprintproject.databinding.WelcomeScreenBindingImpl;
import java.lang.IllegalArgumentException;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.RuntimeException;
import java.lang.String;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
  private static final int LAYOUT_ACTIVITYACCOMMODATIONS = 1;

  private static final int LAYOUT_ACTIVITYDESTINATIONSCREEN = 2;

  private static final int LAYOUT_ACTIVITYDININGESTABLISHMENTSSCREEN = 3;

  private static final int LAYOUT_ACTIVITYLOGISTICSSCREEN = 4;

  private static final int LAYOUT_ACTIVITYTRAVELCOMMUNITY = 5;

  private static final int LAYOUT_CREATEACCOUNTSCREEN = 6;

  private static final int LAYOUT_LOGINSCREEN = 7;

  private static final int LAYOUT_WELCOMESCREEN = 8;

  private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(8);

  static {
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.activity_accommodations, LAYOUT_ACTIVITYACCOMMODATIONS);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.activity_destination_screen, LAYOUT_ACTIVITYDESTINATIONSCREEN);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.activity_dining_establishments_screen, LAYOUT_ACTIVITYDININGESTABLISHMENTSSCREEN);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.activity_logistics_screen, LAYOUT_ACTIVITYLOGISTICSSCREEN);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.activity_travel_community, LAYOUT_ACTIVITYTRAVELCOMMUNITY);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.create_account_screen, LAYOUT_CREATEACCOUNTSCREEN);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.login_screen, LAYOUT_LOGINSCREEN);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.example.sprintproject.R.layout.welcome_screen, LAYOUT_WELCOMESCREEN);
  }

  @Override
  public ViewDataBinding getDataBinder(DataBindingComponent component, View view, int layoutId) {
    int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
    if(localizedLayoutId > 0) {
      final Object tag = view.getTag();
      if(tag == null) {
        throw new RuntimeException("view must have a tag");
      }
      switch(localizedLayoutId) {
        case  LAYOUT_ACTIVITYACCOMMODATIONS: {
          if ("layout/activity_accommodations_0".equals(tag)) {
            return new ActivityAccommodationsBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for activity_accommodations is invalid. Received: " + tag);
        }
        case  LAYOUT_ACTIVITYDESTINATIONSCREEN: {
          if ("layout/activity_destination_screen_0".equals(tag)) {
            return new ActivityDestinationScreenBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for activity_destination_screen is invalid. Received: " + tag);
        }
        case  LAYOUT_ACTIVITYDININGESTABLISHMENTSSCREEN: {
          if ("layout/activity_dining_establishments_screen_0".equals(tag)) {
            return new ActivityDiningEstablishmentsScreenBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for activity_dining_establishments_screen is invalid. Received: " + tag);
        }
        case  LAYOUT_ACTIVITYLOGISTICSSCREEN: {
          if ("layout/activity_logistics_screen_0".equals(tag)) {
            return new ActivityLogisticsScreenBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for activity_logistics_screen is invalid. Received: " + tag);
        }
        case  LAYOUT_ACTIVITYTRAVELCOMMUNITY: {
          if ("layout/activity_travel_community_0".equals(tag)) {
            return new ActivityTravelCommunityBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for activity_travel_community is invalid. Received: " + tag);
        }
        case  LAYOUT_CREATEACCOUNTSCREEN: {
          if ("layout/create_account_screen_0".equals(tag)) {
            return new CreateAccountScreenBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for create_account_screen is invalid. Received: " + tag);
        }
        case  LAYOUT_LOGINSCREEN: {
          if ("layout/login_screen_0".equals(tag)) {
            return new LoginScreenBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for login_screen is invalid. Received: " + tag);
        }
        case  LAYOUT_WELCOMESCREEN: {
          if ("layout/welcome_screen_0".equals(tag)) {
            return new WelcomeScreenBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for welcome_screen is invalid. Received: " + tag);
        }
      }
    }
    return null;
  }

  @Override
  public ViewDataBinding getDataBinder(DataBindingComponent component, View[] views, int layoutId) {
    if(views == null || views.length == 0) {
      return null;
    }
    int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
    if(localizedLayoutId > 0) {
      final Object tag = views[0].getTag();
      if(tag == null) {
        throw new RuntimeException("view must have a tag");
      }
      switch(localizedLayoutId) {
      }
    }
    return null;
  }

  @Override
  public int getLayoutId(String tag) {
    if (tag == null) {
      return 0;
    }
    Integer tmpVal = InnerLayoutIdLookup.sKeys.get(tag);
    return tmpVal == null ? 0 : tmpVal;
  }

  @Override
  public String convertBrIdToString(int localId) {
    String tmpVal = InnerBrLookup.sKeys.get(localId);
    return tmpVal;
  }

  @Override
  public List<DataBinderMapper> collectDependencies() {
    ArrayList<DataBinderMapper> result = new ArrayList<DataBinderMapper>(1);
    result.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
    return result;
  }

  private static class InnerBrLookup {
    static final SparseArray<String> sKeys = new SparseArray<String>(6);

    static {
      sKeys.put(1, "AccountManagementViewModel");
      sKeys.put(2, "DestinationScreenViewModel");
      sKeys.put(3, "DiningScreenViewModel");
      sKeys.put(4, "TravelCommunityViewModel");
      sKeys.put(0, "_all");
      sKeys.put(5, "viewModel");
    }
  }

  private static class InnerLayoutIdLookup {
    static final HashMap<String, Integer> sKeys = new HashMap<String, Integer>(8);

    static {
      sKeys.put("layout/activity_accommodations_0", com.example.sprintproject.R.layout.activity_accommodations);
      sKeys.put("layout/activity_destination_screen_0", com.example.sprintproject.R.layout.activity_destination_screen);
      sKeys.put("layout/activity_dining_establishments_screen_0", com.example.sprintproject.R.layout.activity_dining_establishments_screen);
      sKeys.put("layout/activity_logistics_screen_0", com.example.sprintproject.R.layout.activity_logistics_screen);
      sKeys.put("layout/activity_travel_community_0", com.example.sprintproject.R.layout.activity_travel_community);
      sKeys.put("layout/create_account_screen_0", com.example.sprintproject.R.layout.create_account_screen);
      sKeys.put("layout/login_screen_0", com.example.sprintproject.R.layout.login_screen);
      sKeys.put("layout/welcome_screen_0", com.example.sprintproject.R.layout.welcome_screen);
    }
  }
}
