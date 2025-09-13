#!/bin/bash

echo "🍎 Setting up Wave Game for iOS..."

# Check if Homebrew is installed
if ! command -v brew &> /dev/null; then
    echo "Installing Homebrew..."
    /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
fi

# Install Gradle
if ! command -v gradle &> /dev/null; then
    echo "Installing Gradle..."
    brew install gradle
fi

# Create assets directory if it doesn't exist
mkdir -p assets

echo "📱 iOS Setup Steps:"
echo "1. Make sure you have Xcode installed (you do ✅)"
echo "2. Install Gradle (attempting now...)"

# Try to build the project
echo "🔨 Building the project..."
gradle build

echo ""
echo "📋 Next steps for iOS development:"
echo "1. Run: gradle ios:launchIPhoneSimulator"
echo "2. Or run: gradle ios:launchIPadSimulator" 
echo "3. To build for device: gradle ios:createIPA"
echo ""
echo "🎮 Alternative: Try the desktop version first:"
echo "   gradle desktop:run"
echo ""
echo "📱 For iOS App Store:"
echo "1. You'll need an Apple Developer account"
echo "2. Configure code signing in Xcode"
echo "3. Use gradle ios:createIPA for distribution"
