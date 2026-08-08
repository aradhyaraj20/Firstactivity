# Implementation Plan - CookMate Final Logic & Navigation Polish

Now that the UI is elegant and the core database is ready, this plan implements the final functional connections. This includes filtering, profile menu navigation, and a functional settings screen.

## User Review Required

> [!IMPORTANT]
> I will be adding two new Activities:
> 1. **SettingsActivity:** To handle app preferences like Dark Mode.
> 2. **MyRecipesActivity:** To show a filtered list of recipes created by the user.
> This ensures that every "sub-page" has a clear **Back** option as requested.

## Proposed Changes

### 1. Home Screen Interactivity
- [MODIFY] `HomeFragment.kt`:
    - Implement `chipGroup.setOnCheckedStateChangeListener` to filter recipes by category (Breakfast, Lunch, etc.).
    - Add a "Load Sample Data" button to the empty state so users can quickly populate the app for demonstration.

### 2. Recipe Detail Refinement
- [MODIFY] `RecipeDetailActivity.kt`:
    - Replace the hardcoded "Add to Plan" date with a **MaterialDatePicker** to allow choosing a specific date.

### 3. Profile & Navigation
- [MODIFY] `ProfileFragment.kt`:
    - Link "My Recipes" to `MyRecipesActivity`.
    - Link "Settings" to `SettingsActivity`.
- [NEW] `SettingsActivity.kt` & `activity_settings.xml`:
    - Features: Dark Mode toggle (functional), Notification toggle (mockup), and Unit selection.
- [NEW] `MyRecipesActivity.kt` & `activity_my_recipes.xml`:
    - Uses the existing `RecipeAdapter` to show only user-created recipes.

### 4. Manifest & Navigation
- [MODIFY] `AndroidManifest.xml`: Register the two new activities.

## Verification Plan

### Manual Verification
- **Filtering:** Tap "Breakfast" chip and verify only breakfast recipes appear.
- **Date Picking:** Tap "Add to Plan" in recipe detail and select a future date. Check the Meal Planner for that date.
- **Back Options:** Verify that `SettingsActivity` and `MyRecipesActivity` have working back arrows.
- **Dark Mode:** Toggle Dark Mode in Settings and verify the app theme changes instantly.
