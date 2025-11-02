from flask import Flask, request, jsonify
from model_utils import predict_category

app = Flask(__name__)

@app.route('/predict', methods=['POST'])
def predict():
    if 'imageFile' not in request.files:
        return jsonify({'status': 400, 'message': 'No image provided'}), 400

    image_file = request.files['imageFile']
    try:
        category_name = predict_category(image_file.read())
        return jsonify({'status': 200, 'predictedCategory': category_name}), 200
    except Exception as e:
        return jsonify({'status': 500, 'message': str(e)}), 500

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5001)
